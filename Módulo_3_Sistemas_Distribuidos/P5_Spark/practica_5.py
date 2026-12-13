#!/usr/bin/env python
# coding: utf-8

# ## 1. Enunciado
# En esta actividad se van a aplicar los conceptos vistos a lo largo de esta unidad. Los
# objetivos de aprendizaje a alcanzar en esta actividad son: disponer de las capacidades
# de procesar una gran cantidad de información mediante Spark, saber definir métricas
# y analíticas de los datos procesados, y ser capaces de reproducir y acelerar consultas
# de base de datos con Spark sobre datos estructurados.
# El alcance principal de esta actividad consiste en procesar datos formateados en JSON
# provenientes de la red social Twitter. La fuente de datos está disponible para su
# procesamiento en el siguiente directorio de HDFS: hdfs:///Twitter/(esta carpeta contiene
# tweets extraídos del canal general).
# La actividad consta de lo siguiente:
# 
# 1. Paso 1. Elegir uno de los ficheros de esa carpeta y realizar los estudios que se consideren necesarios sobre los datos que contiene.

# In[1]:


# importamos librerias
import pyspark
from pyspark.sql.session import SparkSession
from pyspark.sql.functions import col

print(f"version de spark: {pyspark.__version__}")


# In[2]:


# creamos sesion de spark
spark_session = SparkSession.builder\
    .appName("practica_5")\
    .getOrCreate()

spark_session


# In[3]:


# lectura del dataframe
dataset = spark_session.read\
    .format("json")\
    .option("multiline", "true")\
    .load("hdfs://eespcacbgdpro01:9000/Twitter/tweets_small.json")

dataset.show(2)


# In[4]:


# realizamos estudios sobre los datos
# dimension del datset
ncolumnas = len(dataset.columns)
nfilas = dataset.select(col("coordinates")).count()

print(f"n_filas = {nfilas} || n_columnas = {ncolumnas}")


# In[5]:


# vemos un resumen de las columnas
dataset.printSchema()


# In[6]:


# eliminamos los duplicados
dataset_sin_duplicados = dataset.dropDuplicates()
nfilasSinDuplicados = dataset_sin_duplicados.count()
print(f"filas eliminadas: {nfilas - nfilasSinDuplicados}")


# In[7]:


# seguimos preprocesando y eliminamos los nulos
from pyspark.sql.functions import size

dataset_sin_nulos = dataset_sin_duplicados \
    .filter(col("text").isNotNull()) \
    .filter(col("lang").isNotNull()) \
    .filter(col("user.screen_name").isNotNull()) \
    .filter(col("entities.hashtags").isNotNull()) \
    .filter(size("entities.hashtags") > 0)

nfilasSinNulos = dataset_sin_nulos.count()
print(f"filas eliminadas: {dataset_sin_duplicados.count() - dataset_sin_nulos.count()}")
print(f"filas totales: {dataset_sin_nulos.count()}")


# 2. Paso 2. Preparar un informe que indique los siguientes aspectos:
# - a. Número de ejecutores y núcleos elegidos.
# - b. Cantidad de datos procesados en función de cada intervalo temporal (hora y día).
# - c. Esquema JSON del contenido de la fuente de datos.
# - d. Los 10 hashtags con mayor número de apariciones (trending topic).
# - e. Trending topic en función de cuatro idiomas del perfil de usuario.
# - f. El usuario con mayor número de seguidores que participó ese día.
# Se recomienda iniciar el análisis sobre un único fichero y, posteriormente, aumentar la cantidad de datos procesados.

# #### b. Cantidad de datos procesados en función de cada intervalo temporal (hora y día).
# 

# In[8]:


from pyspark.sql.functions import to_timestamp, to_date, hour

spark_session.conf.set("spark.sql.legacy.timeParserPolicy", "LEGACY")

df_time = dataset_sin_nulos.withColumn(
    "timestamp",
    to_timestamp("created_at", "EEE MMM dd HH:mm:ss Z yyyy")
)

print("Tweets por día:")
df_time.groupBy(to_date("timestamp").alias("day")) \
    .count() \
    .orderBy("day") \
    .show()

print("Tweets por hora:")
df_time.groupBy(hour("timestamp").alias("hour")) \
    .count() \
    .orderBy("hour") \
    .show()


# #### c. Esquema JSON del contenido de la fuente de datos.

# In[9]:


print("Esquema del dataset:")
dataset_sin_nulos.printSchema()


# #### - d. Los 10 hashtags con mayor número de apariciones (trending topic).

# In[10]:


from pyspark.sql.functions import explode, count

hashtags = dataset_sin_nulos.select(
    explode("entities.hashtags.text").alias("hashtag")
)

print("Top 10 hashtags:")
hashtags.groupBy("hashtag") \
    .agg(count("*").alias("total")) \
    .orderBy(col("total").desc()) \
    .show(10)


# #### - e. Trending topic en función de cuatro idiomas del perfil de usuario.

# In[11]:


from pyspark.sql.functions import row_number
from pyspark.sql import Window

df_lang = dataset_sin_nulos.select(
    "lang",
    explode("entities.hashtags.text").alias("hashtag")
)

hashtags_lang = df_lang.groupBy("lang", "hashtag").count()

window = Window.partitionBy("lang").orderBy(col("count").desc())

top_lang = hashtags_lang.withColumn(
    "rank",
    row_number().over(window)
).filter(col("rank") <= 3)

print("Top hashtags por idioma:")
top_lang.show()


# #### f. El usuario con mayor número de seguidores que participó ese día.
# 

# In[12]:


print("Usuario con más seguidores:")

dataset_sin_nulos.select(
    "user.screen_name",
    "user.followers_count"
).orderBy(col("user.followers_count").desc()) \
 .show(1, truncate=False)


# In[13]:


spark_session.stop()

