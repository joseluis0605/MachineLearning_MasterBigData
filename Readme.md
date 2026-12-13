<div align="center">

# 📊 Máster en Big Data

**Prácticas, ejercicios y código que voy desarrollando durante el máster, organizados módulo a módulo**

![Python](https://img.shields.io/badge/Python-3776AB?style=flat-square&logo=python&logoColor=white)
![Pandas](https://img.shields.io/badge/Pandas-150458?style=flat-square&logo=pandas&logoColor=white)
![Apache Spark](https://img.shields.io/badge/Apache%20Spark-E25A1C?style=flat-square&logo=apachespark&logoColor=white)
![Scala](https://img.shields.io/badge/Scala-DC322F?style=flat-square&logo=scala&logoColor=white)
![Hadoop](https://img.shields.io/badge/Hadoop-66CCFF?style=flat-square&logo=apachehadoop&logoColor=black)
![scikit-learn](https://img.shields.io/badge/scikit--learn-F7931E?style=flat-square&logo=scikit-learn&logoColor=white)
![Status](https://img.shields.io/badge/Estado-En%20curso-yellow?style=flat-square)

</div>

---

## 📌 Sobre este repositorio

Aquí voy subiendo **todo lo que hago durante el Máster en Big Data**: las prácticas entregadas de cada asignatura y el código que escribo por mi cuenta para aprender (notebooks de pruebas, ejercicios extra…).

> 💡 Es un repositorio vivo: se actualiza a medida que avanza el máster.

---

## 🗂️ Módulos

| Módulo | Temática | Estado |
|---|---|---|
| [**1 · Preprocesamiento de datos**](#-módulo-1--preprocesamiento-de-datos) | Pandas, limpieza, EDA y visualización | ✅ |
| [**2 · Bases de datos de nueva generación**](#-módulo-2--bases-de-datos-de-nueva-generación) | Bases de datos relacionales y NoSQL | 🟨 |
| [**3 · Sistemas distribuidos**](#-módulo-3--sistemas-distribuidos) | Hadoop, Scala y Apache Spark | ✅ |
| [**6 · Machine Learning**](#-módulo-6--machine-learning) | Aprendizaje supervisado y no supervisado | ✅ |

**Leyenda:** ✅ Completado · 🟨 En progreso · ⬜ Pendiente

---

## 🧹 Módulo 1 · Preprocesamiento de datos

📁 [`Módulo_1_Preprocesamiento_Datos/`](Módulo_1_Preprocesamiento_Datos)

| Carpeta | Descripción |
|---|---|
| `practica_1/` | Limpieza y preparación del dataset **Census Income (Adult)** de UCI: valores nulos, tipos de variables y transformaciones con Pandas |
| `practica_2/` | **Visualización y análisis exploratorio**: interpretación de gráficos (boxplots, distribuciones) y EDA con Matplotlib y Seaborn |
| `practica_3/` | Preprocesado de texto sobre **IMDB 50K Movie Reviews**: limpieza, normalización, *stopwords* con NLTK y análisis de las reseñas |
| `aprendizaje/` | Código propio: Series y DataFrames en Pandas, lectura de CSV y JSON, y ejercicios por niveles con el dataset del **Titanic** |

**Tecnologías:** Python · Pandas · NumPy · Matplotlib · Seaborn · NLTK

---

## 🗄️ Módulo 2 · Bases de datos de nueva generación

📁 [`Módulo_2_BBDD_Nueva_Generacion/`](Módulo_2_BBDD_Nueva_Generacion)

| Carpeta | Descripción |
|---|---|
| `P1_BBDD_Relacionales/` | Actividad sobre bases de datos relacionales (memoria en PDF) |

---

## ⚡ Módulo 3 · Sistemas distribuidos

📁 [`Módulo_3_Sistemas_Distribuidos/`](Módulo_3_Sistemas_Distribuidos)

| Carpeta | Descripción |
|---|---|
| `P3_Diseno_Sistema_Distribuido/` | Diseño de la arquitectura de un **clúster Apache Hadoop** |
| `P4_Scala/` | Programación en **Scala**: ejercicios de la práctica (factores primos, modelado de clases, colecciones) y ejercicios de aprendizaje propios |
| `P5_Spark/` | Procesamiento de **tweets en JSON con PySpark** sobre HDFS: exploración de los datos, métricas y consultas con Spark SQL |
| `P6_Spark_II/` | Análisis del dataset **NYC Yellow Taxi** (enero 2018) con PySpark sobre HDFS: limpieza, agregaciones y medición de tiempos de ejecución |

**Tecnologías:** Apache Hadoop · HDFS · Scala · PySpark · Spark SQL

---

## 🤖 Módulo 6 · Machine Learning

📁 [`Módulo_6_Machine_Learning/`](Módulo_6_Machine_Learning)

**Prácticas de la asignatura** (`Prácticas_asignatura/`)

| Práctica | Descripción |
|---|---|
| `P1_Aprendizaje_No_Supervisado/` | **Segmentación de clientes** de una compañía financiera: búsqueda del número óptimo de clusters con métricas y gráficas, comparando varios algoritmos de clustering |
| `P2_Aprendizaje_Supervisado/` | **Clasificación de spam** (dataset Spambase de UCI): preprocesado, comparación de regresión logística, Naive Bayes y Gradient Boosting, y análisis de sesgos |

**Código de aprendizaje** (`Codigo_aprendizaje/`)

| Notebook | Descripción |
|---|---|
| `generacion_puntos.ipynb` | Generación de datos sintéticos con distintas formas para probar algoritmos |
| `main1.ipynb` | K-Means, clustering jerárquico, DBSCAN y GMM sobre nubes de puntos |
| `iris_no_supervisado.ipynb` | Pipeline no supervisado completo sobre **Iris**: limpieza y *outliers*, selección de características (PCA, KPCA, SelectKBest), clustering y métricas (Silhouette, ARI) |

**Tecnologías:** Python · Scikit-learn · TensorFlow · Pandas · Seaborn

---

## 🚀 Cómo usarlo

```bash
git clone https://github.com/joseluis0605/master-bigdata.git
cd master-bigdata
pip install pandas numpy matplotlib seaborn scikit-learn nltk pyspark jupyter
jupyter notebook
```

> Las prácticas de Spark (P5 y P6) se ejecutaron sobre un clúster con HDFS. Para probarlas en local, cambia las rutas `hdfs://…` por un fichero local.

---

## 📄 Licencia

Este proyecto está bajo la licencia [MIT](LICENSE).
