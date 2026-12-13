#!/usr/bin/env python
# coding: utf-8

# In[1]:


import pyspark
from pyspark.sql import SparkSession
from pyspark.sql.functions import col, hour, avg
import time

print(f"version spark {pyspark.__version__}")


# In[2]:


# Paso 1: creamos sesion de spark
spark_session = SparkSession.builder\
    .appName("YellowCab_Analysis_JLMJ") \
    .getOrCreate()

spark_session


# In[3]:


# cogemos el tiempo desde que se ha creado la sesion
start = time.time()


# In[4]:


# lectura del dataset
ruta = "hdfs://eespcacbgdpro01:9000/YellowCab/yellow_tripdata_2018-01.csv"
dataframe = spark_session.read.csv(ruta, header=True, inferSchema=True)

dataframe.show(2)


# In[5]:


# vemos el esquema
dataframe.printSchema()


# In[6]:


# vemos la cantidad de datos antes de eliminar columnas
num_rows = dataframe.count()
print(f"Numero de registros: {num_rows}")

# numero de columnas
print(f"numero de columnas: {len(dataframe.columns)}")


# In[7]:


# hacemos una limpieza de los valores nulos de las columnas que nos interesan
dataframe_limpio = dataframe.select(
    col("tpep_pickup_datetime"),
    col("tpep_dropoff_datetime"),
    col("trip_distance"),
    col("fare_amount"),
    col("tip_amount")
).dropna()


# In[8]:


# vemos la cantidad de datos
num_rows = dataframe_limpio.count()
print(f"Numero de registros: {num_rows}")

# numero de columnas
print(f"numero de columnas: {len(dataframe_limpio.columns)}")


# In[9]:


# vemos la velocidad media
from pyspark.sql.functions import unix_timestamp

df_speed = dataframe_limpio.withColumn(
    "duration_hours",
    (unix_timestamp("tpep_dropoff_datetime") - unix_timestamp("tpep_pickup_datetime")) / 3600
)

df_speed = df_speed.filter(col("duration_hours") > 0)

df_speed = df_speed.withColumn(
    "speed",
    col("trip_distance") / col("duration_hours")
)

avg_speed = df_speed.select(avg("speed")).collect()[0][0]

print(f"Velocidad media: {avg_speed} km/h")


# In[10]:


# horas con mas trafico
df_hours = dataframe_limpio.withColumn(
    "hour",
    hour(col("tpep_pickup_datetime"))
)

traffic = df_hours.groupBy("hour").count().orderBy(col("count").desc())

print("Horas con más tráfico:")
traffic.show()


# In[11]:


# histogramas de propinas
# Creamos bins manuales
df_tips = dataframe_limpio.select("tip_amount")

bins = [0, 1, 2, 5, 10, 20, 50]

histogram = []

for i in range(len(bins)-1):
    count = df_tips.filter(
        (col("tip_amount") >= bins[i]) &
        (col("tip_amount") < bins[i+1])
    ).count()

    histogram.append((f"{bins[i]}-{bins[i+1]}", count))

print("Histograma de propinas:")
for h in histogram:
    print(h)


# In[12]:


# cogemos fin de tiempo
end = time.time()


# In[15]:


print("Estudio de escalabilidad:")
print("Tiempo total (seg):", end - start)


# In[16]:


# cerramos sesion
spark_session.stop()


# In[ ]:




