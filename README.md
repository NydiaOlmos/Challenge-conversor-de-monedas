<h1>Challenge "conversor de monedas"</h1>
<p align="left">
 <img src="https://img.shields.io/badge/Status-Finalizado-green">
 <img src="https://img.shields.io/badge/Release_date-July_2025-olive">
</p>

<h2> :memo: Descripción del Proyecto </h2>
<p>Conversor de monedas es el proyecto desarrollado para dar solución al challenge propuesto por Alura Latam y Oracle One en OracleNextEducation G8.</p>
<p>Se trata de un proyecto en dónde se ponen en práctica los primeros 5 cursos. En particular, para practicar el uso y manejo de APIs públicas.</p>
<p>En está ocasión hice uso del la API EchangeRate-API, una API pública para la conversión de diferentes tipos de monedas.</p>

<h2> :point_right: Funcionalidades del proyecto</h2>
<p>El sistema tiene una interfaz gráfica básica en dónde el primer combo box se selecciona la moneda base, el segundo combo box la moneda objetivo, la cantidad a convertir, y finalmente, el botón de conversión en dónde tendremos un pop up con el resultado de la conversión. </p>
<p>Abonado, el historial de conversiones se imprimen en la terminal además de ser guardado en un archivo json.</p>
<p>Cabe mencionar que las opciones de conversión son los códigos de las monedas de distintos países.</p>

![Conversor](https://github.com/user-attachments/assets/5624832e-5260-4e49-8869-3cd278bba41b)



<h2 > :open_file_folder: Acceso al Proyecto</h2>
<p> </p>
<p>Para hacer uso del proyecto es necesario crear una API key de <a href="https://www.exchangerate-api.com/">ExchangeRate-API</a> mediante un correo.</p>

<img width="1920" height="691" alt="API" src="https://github.com/user-attachments/assets/4f679a77-50a2-4be7-9313-57f6c07fcc58" />

<p>Después de obtener su propio API key, es necesario hacer un archivo “config.properties” dentro de la carpeta de configuraciones y agregarlo. 
  El path del archivo sería "…/conversormonedas/src/com.naomi.configuraciones/config.properties". </p>
<p>
  El archivo deberá de contener el siguiente código, en dónde MY_API_KEY debe ser remplazado por su API key que generó anteriormente. No es necesario ponerlo entre comillas.
</p>

```config.properties
api.key = MY_API_KEY
```

<h2> :paw_prints: Desarrolladora del proyecto</h2>
<p>
 <img src="https://avatars.githubusercontent.com/u/111654273?v=4" width=100px>
</p>

<p>
 <a href="https://github.com/NydiaOlmos">Nydia Olmos</a>
</p>




