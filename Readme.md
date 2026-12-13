<div align="center">

# 📊 Máster en Big Data

### Universidad Europea de Madrid

**Mi recorrido por el máster: prácticas, proyectos y código, módulo a módulo**

![Python](https://img.shields.io/badge/Python-3776AB?style=flat-square&logo=python&logoColor=white)
![Apache Spark](https://img.shields.io/badge/Apache%20Spark-E25A1C?style=flat-square&logo=apachespark&logoColor=white)
![Hadoop](https://img.shields.io/badge/Hadoop-66CCFF?style=flat-square&logo=apachehadoop&logoColor=black)
![Scala](https://img.shields.io/badge/Scala-DC322F?style=flat-square&logo=scala&logoColor=white)
![AWS](https://img.shields.io/badge/AWS-232F3E?style=flat-square&logo=amazonwebservices&logoColor=white)
![Azure](https://img.shields.io/badge/Azure-0078D4?style=flat-square&logo=microsoftazure&logoColor=white)
![scikit-learn](https://img.shields.io/badge/scikit--learn-F7931E?style=flat-square&logo=scikit-learn&logoColor=white)
![Estado](https://img.shields.io/badge/Estado-En%20curso-yellow?style=flat-square)

</div>

---

## 🎓 Sobre el máster

El **Máster en Big Data** de la Universidad Europea de Madrid cubre todo el ciclo de vida del dato: desde su **captura, limpieza y almacenamiento** hasta su **procesamiento distribuido**, su **despliegue en la nube** y su **explotación con Machine Learning y analítica de negocio**.

Lo curso después de graduarme en **Ingeniería de la Ciberseguridad** y terminar el **Máster en Inteligencia Artificial**, para completar mi perfil con la parte de ingeniería de datos: trabajar con grandes volúmenes de información, en entornos distribuidos y en la nube.

En este repositorio guardo **todo lo que hago durante el máster**: las prácticas entregadas de cada asignatura y el código que escribo por mi cuenta para aprender.

> 💡 Repositorio vivo: se actualiza a medida que avanzo en el máster.

---

## 🧠 Qué estoy aprendiendo

| Área | Competencias | Herramientas |
|---|---|---|
| **Preparación de datos** | Limpieza, tratamiento de nulos y *outliers*, EDA, visualización, preprocesado de texto | Pandas · NumPy · Matplotlib · Seaborn · NLTK |
| **Bases de datos** | Bases de datos relacionales y NoSQL, BBDD distribuidas, teorema CAP | SQL · NoSQL |
| **Procesamiento distribuido** | Diseño de clústeres, procesamiento masivo, programación funcional | Hadoop · HDFS · Spark · PySpark · Spark SQL · Scala |
| **Cloud Computing** | Arquitecturas escalables, despliegue de servicios, seguridad y auditoría | AWS · Microsoft Azure |
| **Negocio y gobierno del dato** | Gobierno y calidad del dato, linaje, MLOps, Business Analytics | Balanced Scorecard · CRM |
| **Machine Learning** | Aprendizaje supervisado y no supervisado, evaluación de modelos, sesgos | Scikit-learn · TensorFlow |

---

## 🗂️ Módulos

| # | Módulo | Prácticas | Estado |
|---|---|---|---|
| 1 | [Preprocesamiento de datos](#1--preprocesamiento-de-datos) | 3 + código propio | ✅ |
| 2 | [Bases de datos de nueva generación](#2--bases-de-datos-de-nueva-generación) | 1 | 🟨 |
| 3 | [Computación en sistemas distribuidos](#3--computación-en-sistemas-distribuidos) | 4 | ✅ |
| 4 | [Cloud Computing](#4--cloud-computing) | 3 | ✅ |
| 5 | [Modelos de servicio](#5--modelos-de-servicio) | 2 | ✅ |
| 6 | [Machine Learning](#6--machine-learning) | 2 + código propio | ✅ |

**Leyenda:** ✅ Completado · 🟨 En progreso · ⬜ Pendiente

---

### 1 · Preprocesamiento de datos
📁 [`Módulo_1_Preprocesamiento_Datos/`](Módulo_1_Preprocesamiento_Datos)

| Práctica | Descripción |
|---|---|
| `practica_1/` | Limpieza y preparación del dataset **Census Income (Adult)** de UCI |
| `practica_2/` | **Visualización y análisis exploratorio** de datos |
| `practica_3/` | Preprocesado de texto sobre **IMDB 50K Movie Reviews** para análisis de sentimiento |
| `aprendizaje/` | *Código propio*: Series y DataFrames en Pandas y ejercicios por niveles con el dataset del **Titanic** |

### 2 · Bases de datos de nueva generación
📁 [`Módulo_2_BBDD_Nueva_Generacion/`](Módulo_2_BBDD_Nueva_Generacion)

| Práctica | Descripción |
|---|---|
| `P1_BBDD_Relacionales/` | Introducción a las **bases de datos distribuidas** y el **teorema CAP**: modelos relacionales frente a NoSQL de agregados |

### 3 · Computación en sistemas distribuidos
📁 [`Módulo_3_Sistemas_Distribuidos/`](Módulo_3_Sistemas_Distribuidos)

| Práctica | Descripción |
|---|---|
| `P3_Diseno_Sistema_Distribuido/` | Diseño de una arquitectura de procesamiento masivo con **Apache Hadoop**, incluido el hardware necesario |
| `P4_Scala/` | Programación funcional en **Scala**: factores primos, modelado de clases y colecciones |
| `P5_Spark/` | Análisis de **tweets en JSON con PySpark** sobre HDFS: métricas y consultas con Spark SQL |
| `P6_Spark_II/` | Procesamiento del dataset **NYC Yellow Taxi** con PySpark sobre HDFS: limpieza, agregaciones y tiempos de ejecución |

### 4 · Cloud Computing
📁 [`Módulo_4_Cloud_Computing/`](Módulo_4_Cloud_Computing)

| Práctica | Descripción |
|---|---|
| `P1_Diseno_AWS_Arquitectura/` | **Arquitectura en AWS de tres capas** para una tienda online que escala en picos como el Black Friday: VPC con subredes públicas y privadas, balanceo de carga, EC2 y base de datos |
| `P2_Azure/` | **Despliegue de servicios en Microsoft Azure**: máquinas virtuales, almacenamiento compartido, web estática en almacenamiento de objetos y gestión por línea de comandos |
| `P3_Auditoria/` | **Auditoría de seguridad** de una red de máquinas virtuales (servidor web, base de datos y cliente): vulnerabilidades, criticidad y plan de mitigación *(en equipo)* |

### 5 · Modelos de servicio
📁 [`Módulo_5_Modelos_Servicios/`](Módulo_5_Modelos_Servicios)

| Práctica | Descripción |
|---|---|
| `P1_Caso_Uber/` | **Marco de gobierno del dato** en un entorno corporativo: linaje técnico y calidad de los datos *(en equipo)* |
| `P2_MBA/` | **Aurora Credit Scoring**: modelo de riesgo financiero con Business Analytics, MLOps y un CRM con Balanced Scorecard *(en equipo)* |

### 6 · Machine Learning
📁 [`Módulo_6_Machine_Learning/`](Módulo_6_Machine_Learning)

| Práctica | Descripción |
|---|---|
| `Prácticas_asignatura/P1_Aprendizaje_No_Supervisado/` | **Segmentación de clientes** de una compañía financiera: elección del número de clusters con métricas y comparación de algoritmos |
| `Prácticas_asignatura/P2_Aprendizaje_Supervisado/` | **Detección de spam**: regresión logística, Naive Bayes y Gradient Boosting, con análisis de sesgos |
| `Codigo_aprendizaje/` | *Código propio*: K-Means, clustering jerárquico, DBSCAN y GMM sobre datos sintéticos e Iris, con PCA, KPCA y métricas (Silhouette, ARI) |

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

## 🔗 Otros repositorios

- 🤖 [**Máster en Inteligencia Artificial**](https://github.com/joseluis0605/master-ia) · [TFM: traductor de voz](https://github.com/joseluis0605/master-ia-tfm-traductor-voz)
- ⚡ [**Curso de PySpark**](https://github.com/joseluis0605/curso-pyspark), que hago por mi cuenta
- 🧪 [**ML Entrenamientos**](https://github.com/joseluis0605/ml-entrenamientos): mis entrenamientos de modelos sobre distintos datasets

---

📄 Licencia [MIT](LICENSE) · 💼 [LinkedIn](https://www.linkedin.com/in/joseluismezquita)
