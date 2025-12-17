# Pisos Indalo – Gestión de apartamentos turísticos

Aplicación de escritorio en Java Swing para gestionar el alta de apartamentos turísticos (arrendadores e inmuebles), mostrando un resumen de los datos introducidos y simulando parte del flujo de trabajo de una empresa ficticia llamada **Pisos Indalo**.

---

## Descripción del proyecto

El proyecto implementa una ventana principal con menús y botones gráficos desde la que se abre un diálogo modal de alta de pisos.  
El usuario puede introducir los datos personales del arrendador, los datos del inmueble, información opcional sobre niños y generar un resumen organizado por pestañas.

---

## Contenido de la publicación

La estructura recomendada del repositorio en GitHub es:

- `desarrollo/`  
  - Directorio del proyecto Java completo (código fuente y recursos).  
- `ejecutable/`  
  - Fichero ejecutable de la aplicación `Indalo Pisos.jar`.  
- `documentacion_tecnica/`  
  - Javadoc generado del proyecto.  
- `documentos/`  
  - Documento sobre usabilidad de la aplicación.  
- `README.md`  
  - Este fichero de descripción en Markdown.

---

## Desarrollo del proyecto

El proyecto se ha desarrollado en Java utilizando la biblioteca Swing para la interfaz gráfica y organizando la aplicación en varias clases principales:

- `VentanaPrincipal`: ventana principal con barra de menús, botones de alta y baja y acceso al diálogo de alta de pisos.  
- `JdialogPisos`: diálogo modal que contiene los formularios de arrendador, inmueble, niños y el panel de resumen.  
- `PanelArrendador`: formulario de datos personales del arrendador con validación mediante `InputVerifier` y máscaras de formato.  
- `PanelInmueble`: formulario de datos del inmueble (dirección, provincia, fechas, huéspedes, dormitorios, baños, camas, niños y cálculo de precio con descuento).  
- `PanelNinios`: panel auxiliar para edad del niño y extras (cuna o cama supletoria).  
- `PanelResumenPisos`: panel con pestañas que muestra el resumen de todos los datos introducidos.  
- `ImagenesPisos` y `CabeceraAltaPisos`: paneles decorativos para mostrar imágenes de pisos y la cabecera del formulario.

El punto de entrada `Main` configura algunos colores globales mediante `UIManager` y lanza la ventana principal.

---

## Despliegue

### Windows

1. Asegurarse de tener instalado **Java Runtime Environment (JRE) 8 o superior**.  
2. Descargar el fichero `Indalo Pisos.jar` desde el directorio `ejecutable/` del repositorio.  
3. Hacer doble clic sobre el `.jar`.

### Línea de comandos

1. Situarse en el directorio donde se encuentre `Indalo Pisos.jar`.  
2. Ejecutar:

```bash
java -jar "Pisos Indalo.jar"
```

---

## Construido con

- **Java SE**  
- **Swing** para la interfaz gráfica (`JFrame`, `JDialog`, `JPanel`, `JTabbedPane`, `JMenuBar`, etc.).  
- Componente **JDateChooser** de `com.toedter.calendar` para la selección de fechas.  
- IDE recomendado: **IntelliJ IDEA / NetBeans / Eclipse** (cualquiera compatible con proyectos Java estándar).

---

## Versionado

- Versión inicial del proyecto: **1.0**.  

---

## Autores

- **Manuel Ramos Sánchez** – Desarrollo del proyecto “Swing_P02_compendio”.  
- **[@auronel](https://github.com/auronel)** – Publicación y mantenimiento del repositorio en GitHub.

---

## Licencia

Este proyecto se distribuye con una licencia académica para uso educativo en el ciclo **DAM-DI** del IES Al-Ándalus.  

---

## Recursos adicionales

- Repositorio del proyecto en GitHub:  
  [Repositorio en GitHub](https://github.com/auronel/Swing_P02_compendio.git)
- Documentación técnica (Javadoc) disponible en el directorio `documentacion_tecnica/`.  
- Documento de usabilidad disponible en el directorio `documentos/`.