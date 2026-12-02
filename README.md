# ATLAS. — Tus mapas de fantasía, dibujados por ti

App de Android nativa (Kotlin y Compose), de la familia: misma cuenta, misma firma y se actualiza sola como las demás.
Paquete `com.gonzalo.atlas`. Hasta la 0.15.0 era una app de Godot (2D y 3D, con terreno procedural); está en la
etiqueta `v0.15.0`.

## 2.3.1 — continentes que se mueven

- **Las tierras generadas se pueden mover.** Mundo → «Tierras generadas»: se arrastra una en el mapa (se ve su forma
  donde va a quedar) y al soltarla se redibuja ahí. Si toca a otra, se funden en una sola; si se aparta, vuelven a ser
  dos, cada una con su costa entera. También se les puede dar otra forma o borrarlas. Todo se deshace de una vez.
- Para que moverlas no deje restos, las tierras generadas ya no se dibujan en tus capas: van en **dos capas suyas que la
  app crea y redibuja sola**, «Tierra y mar (generados)» (abajo del todo) y «Costas (generadas)» (de referencia, bajo
  tus líneas: el bote y los territorios se ciñen a ella). Lo que pintes a mano en esas dos capas se pierde al redibujar.
- Se mueve la tierra generada (su costa y su color), **no lo que hayas dibujado encima** en tus capas, ni sus lugares,
  rótulos o territorios: conviene colocar los continentes antes de detallarlos.
- Las tierras generadas con la 2.3.0 o antes quedaron dibujadas en «Líneas» y «Color»: esas no se mueven ni se funden
  con las nuevas.

## 2.5.0 — una imagen como mapa

- Un mapa hecho en otro programa (exportado a PNG, JPG o WebP) puede ser el propio mapa. En «Mapa nuevo» → Tamaño del lienzo → **De una
  imagen…**: el lienzo mide lo que la imagen y ella queda en una capa «Mapa», debajo de todas. Encima se pinta como siempre: fronteras
  (la capa de Líneas y los territorios), color, rutas, lugares y nombres.
- En un mapa que ya tienes: Capas → **Poner una imagen como mapa (debajo de todo)**. Entra a su tamaño, centrada, sin agrandarse; lo que
  ya había pintado queda encima. Para cambiar la imagen por otra exportación del mismo tamaño, se pone la nueva (cae en el mismo sitio)
  y se borra la capa de la anterior.
- Entra hasta 8.192 px de lado a todo detalle; una más grande, a la mitad las veces que haga falta (se dice). Las grandes se leen por
  franjas, sin tener la imagen entera en memoria.

## 2.4.1 — lo borrado se queda borrado

- Vaciar una capa, cortar a otra capa o deshacer un cambio de capas borra también del disco lo que la capa tenía: antes, al volver a
  abrir el mapa, reaparecía lo borrado (una capa vaciada volvía llena; lo cortado salía duplicado).
- Si el mapa no se puede guardar entero (sin sitio en la tableta, un error del disco), se avisa, lo que falta sigue pendiente y no se
  sube a medias. Antes el fallo pasaba en silencio.
- Con Difuminar o Licuar puestos, un pellizco para acercar ya no se lleva tu último trazo: se quita solo lo que la pasada llevara hecho.
- «Insertar una foto» con una imagen enorme ya no da un tirón ni falla en silencio: se abre aparte, a un tamaño que cabe, y si no se
  puede, se dice.

## 2.4.0 — capas de verdad y el mundo en el tiempo

- **Grupos de capas.** «+ Grupo» mete la capa elegida en un grupo nuevo; desde las opciones de cada capa («⋯» → Grupo) se mete
  en uno que ya existe o se saca. El grupo se ve o se esconde entero, se pliega en la lista, se sube y se baja junto, se
  deshace (sus capas quedan sueltas) o se borra con sus capas. Las capas de un grupo van siempre seguidas.
- **Máscaras de capa.** «⋯» → Máscara → «Añadir una máscara»: lo que pintas en ella esconde la capa y borrar la vuelve a
  enseñar, sin perder nada de la capa. Se elige tocando su miniatura (al lado de la de la capa), se apaga y se enciende, se
  invierte, se aplica (borra de la capa lo escondido) o se quita. Se ve igual de lejos, de cerca y al exportar. Combinar abajo
  aplica antes las máscaras. Límite: transformar mueve la capa, no su máscara.
- **Acabado de la costa** (Mundo → Acabado de la costa): líneas de agua alrededor de las tierras generadas (de 2 a 5, cada vez
  más lejos y más apagadas) y una sombra suave en el mar pegada a la costa, en su propia capa sobre el mar. Se rehace sola al
  mover o cambiar una tierra. Solo con tierras generadas: una costa dibujada a mano no dice dónde está la tierra.
- **Tiempos de viaje.** Al elegir una ruta, además de su largo, los días a pie, a caballo y en carro (por mar, en barco), con
  las velocidades del mundo (Mundo → Viajes; la calzada es la referencia, por camino se va a un 85 % y por sendero a un 65 %).
  «Apuntarlo en la Crónica» lo deja escrito.
- **Línea del tiempo** (Mundo → Línea del tiempo): cambios de los territorios con su año (pasa a ser de otro, se hace
  independiente, aparece, desaparece; una ocupación se ve rayada con el color de antes) y el mapa de cada año, con las
  guerras de Guerras en sus años («Empieza» y «Termina») y el año de ahora del mundo. Mientras se ve un año, abajo sale
  «AÑO 341 · Sin año». Lo dibujado no tiene año: vale siempre.
- **Medir el trazo** (Acciones → Medir el trazo): con él encendido se dibuja como siempre y da, al momento, el retraso del
  lápiz al dibujo (mediana y peor 5 %), las imágenes por segundo, lo que tarda en pintarse cada imagen, lo que tarda el
  motor en estampar y los puntos por segundo del lápiz; «Compartir el informe» lo manda con el modelo de la tableta. No mide
  el retraso propio de la pantalla.
- La ficha de cada mapa en la cuenta lleva de qué es (mundo, continente, región, ciudad…), para el visor de mapas de Nova,
  Lyra y Polaris.

## 2.3.0 — hasta el metro

- **Acercarse hasta 262.144 aumentos.** Antes, 32. Con un mapa a 1 km por píxel, un metro mide entonces 262 px de pantalla;
  a 5 km por píxel, 52. El tope se ajusta a la escala del mapa (hasta que un metro mide unos 400 px). La cuadrícula y la
  barra de escala bajan a metros y centímetros («CASILLA 2 M · 4 M²»).
  - Cómo: un trazo guarda su origen con doble precisión y sus puntos medidos desde él; la vista lleva el centro con doble
    precisión y dibuja en un «marco local» cercano a lo que se ve (las cuentas de dibujo de Android van con decimales
    cortos: a 200.000 aumentos, medir desde la esquina del mapa descoloca todo decenas de píxeles).
  - Lo dibujado de cerca no cabe en un píxel del mapa: queda **guardado como datos** y se rehace al tamaño de la pantalla.
    De lejos deja de verse (un trazo cien veces más fino que un píxel no se pinta).
  - **El tamaño del pincel se mide en la pantalla al acercarse**: el pincel no engorda con el acercamiento, así que cuanto
    más cerca, más fino sale el trazo en el mapa. A tamaño real o de lejos, como antes. Se puede dejar fijo en el mapa en
    Acciones («Tamaño del pincel fijo en el mapa»).
  - Lugares, rótulos y tus dibujos se colocan y se mueven con doble precisión; los nuevos nacen del tamaño que se ve.
  - Caben hasta 24.000 trazos por capa como datos (antes 4.000) y se guardan en trozos de 256: al guardar solo se
    reescribe el trozo que cambia.
  - Límites: difuminar, licuar y transformar trabajan con los píxeles del mapa (no se dejan usar a más de 32 aumentos, y
    usados sobre una zona con detalle fino lo dejan como píxeles: la app avisa). La selección, las rutas, las secciones, la
    regla y los territorios van con medidas cortas: hasta 2.000 aumentos. «Unir mapas» sigue uniendo solo los píxeles.
- **Bote de pintura.** Ahora también en la barra de arriba. Rellena **por color**: todo lo que es igual a donde tocas,
  hasta donde cambia (una línea, otro color). En vacío rellena la zona cerrada; sobre un color, lo cambia por el nuevo.
  - Antes solo miraba la capa de referencia («Líneas»): si las líneas estaban en la capa «Color» (la elegida al empezar),
    el relleno las ignoraba y se desbordaba. Ahora mira las capas de referencia que tengan dibujo **y la capa en la que
    pintas**.
  - Rellena a la escala a la que se mira (de cerca se ciñe a las líneas con toda su finura) y la zona se guarda como
    **forma**, no como píxeles: nítida a cualquier acercamiento y sin estropear lo dibujado de cerca en esa parte.
  - De cerca, la zona tiene que caber en lo que se ve: si se sale (o no está cerrada), no rellena y lo dice.
- **Dibujos del Taller en alta resolución.** Se guardaban con los píxeles que ocupaban en el lienzo (un dibujo pequeño,
  70 px). Ahora se rehacen desde sus trazos hasta unos 1.536 px de lado. Además, al pintarlos pequeños en el mapa se
  reducen promediando bien (antes se deshacían). Los dibujos ya guardados que conservan sus trazos se rehacen solos, una
  vez, al abrir la app.
- **Capas.** Una capa nueva aparece al momento en la lista (antes había que salir del panel y volver a entrar); el botón
  es «+ Capa nueva» y un aviso dice cuál se ha creado. Cada capa tiene a la vista «⋯» (sus opciones) y una papelera para
  borrarla (deshacer la recupera). Lo mismo valía para los demás paneles: ahora se ponen al día solos.
- **Continentes que se unen.** Si generas una tierra donde ya hay otra generada, se funden en una sola: se borra la costa
  que queda tierra adentro, la nueva no se dibuja donde ya era tierra y el mar no tapa la tierra que había. Se puede
  desactivar al generarla. Solo con tierras generadas desde esta versión (el mapa las recuerda desde ahora).

## 2.2.0 — la app, por mundos

- **Fuera y dentro.** Fuera: Portada, **Mundos**, Taller y Ajustes. Al entrar en un mundo cambia la interfaz (misma
  familia, cabecera azul con el nombre del mundo) y su barra es **Mapas · Política · Guerras · Crónica**.
- **Mapas del mundo**: «+ Mapa nuevo» pregunta **de qué es** (el mundo entero, un continente, una región o un reino, una
  ciudad, un lugar, otra cosa) y quedan agrupados así. Se puede cambiar después.
- **Política**: la situación general del mundo y sus potencias (tipo, gobierno, gobernante, capital, situación actual,
  ejército, economía…), con sus **relaciones** entre ellas (aliados, enemigos, en guerra, vasallo y señor, comercio,
  tregua; al ponerla en una queda puesta en la otra) y las guerras en las que andan. Los territorios que pintas en los
  mapas aparecen aquí solos, y un reino pintado en varios mapas con el mismo nombre es la misma ficha.
- **Guerras**: estado (se avecina, en curso, en tregua, terminada), los dos bandos (las potencias de Política), causa,
  dónde se lucha, resultado y cómo va. En curso o en tregua, los bandos quedan así también en sus relaciones.
- **Crónica**: lo demás (personajes, lugares, pueblos, historia, fe).
- **Al dibujar sigue arriba la barra del mundo**: saltas a Política o Guerras y, al volver a Mapas, sigues dibujando
  donde estabas. Y «Consultar sin salir» abre al lado del lienzo la situación, las guerras y lo escrito de cada potencia
  (la del territorio que tengas elegido, abierta).
- **Pinceles de Procreate, decodificados con archivos reales.** Se han decodificado 561 pinceles reales (los de serie de
  Procreate y colecciones de autores, de un repositorio público; no van en este repositorio) y se ha comparado cada uno
  con la miniatura del trazo que Procreate guarda dentro. De ahí sale el importador nuevo: el espaciado se guarda al
  cuadrado; la punta se invertía dos veces (por eso algunos salían como cuadrados macizos); lo blanco pinta;
  «shapeRotation» sigue la dirección; el grano va a su tamaño real. Motor: modo **veladura** (la presión marca la
  opacidad máxima, como pinta Procreate) y las puntas finas ya no se apagan al estampar pequeño. Límite que queda: 418
  de esos 561 no traen su punta (usan imágenes internas de Procreate que no vienen en el archivo); esos llevan la punta
  de ATLAS que más se parece y no salen iguales.

## 2.1.1

- **Continentes**: se eligen los colores de la tierra y del mar (o el color que tengas puesto).
- **Con el dedo**: Acciones → «afilar el principio y el final de los trazos» se puede quitar (así el trazo no cambia nada al
  levantar el dedo; con él puesto, la punta final se afila al levantar, como en Procreate).

## 2.1.0

- **Selección automática**: en Selección → Automática, toca dentro de una zona cerrada por tus líneas (un reino, una isla,
  un lago) y queda seleccionada entera, para pintarla por dentro con cualquier pincel sin salirte. Se suma y se resta
  como las demás.
- **Se acuerda de cómo dibujabas**: el pincel, la goma, los tamaños, el color y su historial, la estabilización y las
  preferencias (dibujar con el dedo, girar el lienzo) se conservan de un mapa a otro y al volver a abrir la app.
- El botón del lápiz, apretado, borra. Un lienzo infinito nuevo se abre a tamaño real (un píxel del lienzo, uno de la
  pantalla). En los lienzos con tamaño ya no se pinta fuera del borde.
- Medido en las pruebas: lo que se ve con el lápiz apoyado y lo que queda al soltarlo son la misma imagen (solo se
  completa la punta final del trazo).

## 2.0.0 — motor de dibujo propio

- **Motor de pinceles nuevo, hecho para ATLAS** (se quita androidx.ink). Un trazo es una fila de estampas de la punta del
  pincel (forma × grano, el modelo de Procreate), calculadas píxel a píxel con 16 bits de transparencia. Lo que se ve
  mientras dibujas es exactamente lo que queda al soltar (es la misma pintura), y cada trazo se guarda como datos y se
  vuelve a pintar al tamaño de la pantalla al acercarte: nítido a cualquier acercamiento (hasta 32×), con grano y todo, en
  cualquier Android. Rellenar, difuminar o ajustar una zona deja solo esas teselas como píxeles (no toda la capa).
- **56 pinceles de serie** en ocho categorías (Bocetos, Entintado, Pintura, Acuarela, Aerógrafo, Texturas, Cartografía y
  **Sellos del mapa**: montañas, colinas, pinar, bosque, hierba, pantano, dunas, olas…). Estudio del pincel con todo:
  dureza, flujo, espaciado, dispersión, estampas por punto, giro, acimut, volteo, grano (escala, profundidad, móvil),
  bordes húmedos, mezcla con lo que hay (óleo), presión, inclinación, velocidad, azar de tamaño, opacidad y color, afilado.
  Con el dedo (sin presión), los pinceles se afilan solos al empezar y al acabar.
- **Formas rápidas**: deja el lápiz quieto al acabar un trazo y se convierte en recta, arco, línea quebrada, elipse,
  círculo, triángulo, rectángulo o polígono; arrastra sin levantar para ajustarla.
- **Selección** (a mano, rectángulo, elipse; sumar, restar, invertir): pintar, borrar, rellenar y ajustar solo dentro;
  copiar o cortar a una capa; mover y transformar lo seleccionado.
- **Capas**: máscara de recorte, 17 modos de fusión, bote de pintura y cuentagotas en la barra lateral.
- **Ajustes** con vista al momento: tono/saturación/brillo, brillo y contraste, balance de color, mapa de degradado,
  invertir, desenfoque gaussiano y de movimiento, enfocar, ruido y **licuar** (empujar, remolino, pellizcar, hinchar).
- **Simetría** (espejo, cuatro, radial) al dibujar.
- **Generar un continente** (Mundo): das el ancho y el alto en km y eliges el tipo (un continente, dos, archipiélago, mar
  interior, costa); se ve en el lienzo antes de ponerlo. La costa queda como trazos de tinta en la capa de líneas (sirve
  para rellenar y marcar territorios), con la tierra y el mar de color si quieres, y fija la escala del mapa si no la tenía.
- **Pinceles .brush**: exportar los tuyos e importarlos en otro ATLAS idénticos. De los de Procreate se leen la punta, el
  grano y los ajustes principales (su formato no está documentado: no salen idénticos). Los .brush exportados siguen la
  estructura de Procreate, pero **no se ha podido comprobar que Procreate los abra**.
- Los trazos guardados por la 1.3.0 como vectores (de otro motor) se quedan como píxeles: no se pierde nada dibujado.
- Sin probar en un dispositivo real (aquí no hay emulador): la latencia del trazo y el rendimiento con pinceles muy
  grandes están por medir en tu tableta.

## 1.3.0

- **Trazos nítidos a cualquier acercamiento.** Antes, al levantar el lápiz el trazo pasaba a los píxeles de la capa y, de
  cerca, se veía borroso (un píxel del lienzo ocupaba varios de la pantalla). Ahora cada trazo de tinta se guarda también
  como vector y, de cerca, se pinta a la resolución de la pantalla: queda igual que mientras lo dibujabas. Los píxeles de
  la capa se siguen usando de lejos, para rellenar, exportar y subir. Se guardan con el mapa (siguen nítidos al volver a
  abrirlo). Difuminar, los ajustes, transformar, rellenar o combinar una capa dejan sus trazos solo como píxeles. En
  Android anterior al 14, los pinceles con textura se ven de cerca como píxeles (Ink no los sabe pintar ahí).
- **En el móvil**: la barra de arriba no cabía (se salían la goma, las capas y el color). En pantallas estrechas, las
  herramientas de dibujo van en una segunda fila y los paneles se ajustan al ancho. El norte, abajo a la derecha.

## 1.2.3

- **Arreglado: el trazo se movía de sitio al levantar el lápiz.** Ink pinta ahora el trazo en curso en coordenadas de
  pantalla, sin transformaciones, y al terminar ATLAS pasa cada punto al lienzo con la vista exacta que había al dibujarlo
  (y el tamaño del pincel según el acercamiento): el trazo queda justo donde lo hiciste, con el lienzo girado o acercado.

## 1.2.2

- **Mapas** (antes «Mapa»): elegir dónde dibujar. Seguir con el mapa en el que estabas, abrir cualquiera de tus mundos, hacer
  un mapa nuevo en un mundo que ya tienes o empezar un mundo nuevo. Al dibujar, «Galería» vuelve aquí.

## 1.2.1

- **Arreglado: lo dibujado se borraba al levantar el lápiz.** El trazo en curso lo pinta Ink en pantalla; al terminar hay que
  pasarlo a la capa, y en muchos dispositivos eso no salía (los pinceles con textura o grano solo se podían pasar en la GPU
  y con Android 14 o más). Ahora, si la GPU no lo da, ATLAS pinta el trazo él mismo: su contorno con el grano del pincel, o
  sus sellos uno a uno con la presión. Y si algún trazo no llegara a la capa, lo dice en pantalla en lugar de desaparecer.
- **Secciones del terreno** (Mundo → Secciones): marcos con su tamaño en km, hechos arrastrando (se ven sus km mientras) o
  escribiendo el ancho y el alto. Con una activa, lo que dibujas y rellenas no se sale de ella (fuera se ve un velo): lo de
  dentro mide eso como mucho. Se puede ir a ella, renombrarla, borrarla o dibujar otra vez en todo el lienzo.

## 1.2.0 — una app de dibujo de verdad, vuelta hacia los mundos

- **La mesa de dibujo como Procreate.** Al dibujar, el lienzo ocupa toda la pantalla (sin la cabecera de la familia): barra
  oscura arriba con Galería, Acciones, Ajustes, Transformar, Calco y Mundo a la izquierda, y Pintar, Difuminar, Borrar, Capas
  y el color a la derecha; barra lateral con tamaño, cuentagotas, opacidad, deshacer y rehacer; paneles oscuros flotantes.
- **Biblioteca de pinceles** por categorías (Bocetos, Entintado, Pintura, Aerógrafo, Texturas, Cartografía, Importados, Míos),
  33 de serie, con la muestra de su trazo. Pintar, difuminar y borrar eligen pincel cada uno.
- **Estudio del pincel**: estabilización propia, espaciado, dispersión, giro al azar, punta que sigue la dirección, afilado
  al empezar y al terminar, forma (redonda, plana, o puntas de textura: suave, áspera, salpicadura, carbón, hojas, piedras,
  hierba, olas), achatado y ángulo, grano (papel, lienzo, ruido, rayado, piedra, arena) y su escala, presión → tamaño y
  opacidad, velocidad → tamaño, inclinación → tamaño, acumular, tamaño y opacidad. Duplicar, restablecer y borrar.
- **Difuminar** con cualquier pincel (arrastra la pintura, como el dedo de Procreate).
- **Color**: disco, clásico, valores (tono, saturación, brillo, rojo, verde, azul y código) y paletas, con historial.
- **Capas** con miniatura, letra del modo de fusión y casilla de ver; al tocar la elegida, sus opciones (nombre, opacidad,
  fusión, bloquear transparencia, referencia, subir, bajar, duplicar, combinar, rellenar, vaciar, borrar). Abajo, el color de
  fondo.
- **Ajustes**: tono, saturación y brillo, y desenfoque gaussiano de la capa. **Transformar** la capa: mover, escalar, girar,
  voltear.
- **Gestos**: dos dedos tocando, deshacer; tres, rehacer; con el lápiz, un dedo quieto coge el color.
- **Cuadrícula en km encendida** en los mapas, con «CASILLA … · … KM²» siempre a la vista junto a la escala.

## 1.1.0

- **Estabilización del trazo**, como la StreamLine de Procreate (en Pinceles, de 0 a 100 %): el pincel va detrás del lápiz
  a una distancia que crece con la estabilización y solo avanza cuando el lápiz tira de él; al levantarlo, la línea llega
  hasta donde lo levantaste. Con 0 %, el trazo directo de Ink con predicción (lo más inmediato).
- **Calco**: una imagen detrás (o encima) del dibujo para calcarla y darle tu estilo, en el mapa y en el Taller. Se mueve
  con un dedo y se escala y gira con dos (herramienta «Mover el calco»), con su opacidad, se puede reflejar y no sale al
  exportar ni en la lámina.
- **Lienzo infinito** por defecto en los mapas nuevos y siempre en el Taller (sigue creciendo hacia donde dibujes).
- **Papel de cualquier color** (Más → Otro color de fondo), además de los de siempre.
- **Mapas dentro de mapas**: un lugar o un territorio puede llevar su propio mapa (el plano de la iglesia, de la ciudad, de
  la región). Con «Mover», tocarlo lo abre; arriba sale «← Volver a…». «+ Dibujar su mapa» lo crea ya vinculado.
- **Pinceles de Procreate**: Pinceles → Importar (.brush o .brushset). Se usa su punta (Shape.png) como sello a lo largo
  del trazo y su grano (Grain.png) como textura, con su nombre, espaciado, tamaño y escala del grano. Procreate no publica
  su formato: el resto de ajustes (dinámicas, afilado, color…) no se traducen.

## 1.0.0 — la nueva ATLAS

ATLAS no genera nada: **tú dibujas el mapa** y ATLAS te da las herramientas de dibujo y todo lo de un mapa encima.

- **Dibujo.** Trazo de baja latencia con la biblioteca Ink de Google: el trazo en curso se pinta en el búfer delantero de la
  pantalla y se predice por dónde va el lápiz. Pinceles con presión: pluma, rotulador, lápiz con grano, carboncillo,
  pincel, acuarela, aerógrafo, tiza, resaltador, línea discontinua y de puntos; goma y goma suave (también la goma del
  lápiz). La opacidad es por trazo (no se oscurece donde se cruza). Relleno por zonas cerradas por tus líneas,
  cuentagotas, color (tono, saturación y brillo, recientes y paletas de mapa).
- **Capas.** Tantas como quieras, con opacidad, modos de fusión (multiplicar, pantalla, superponer, luz suave…), bloqueo de
  transparencia, capa de referencia (el relleno y los territorios miran sus líneas), ordenar, duplicar, combinar, vaciar
  e importar una imagen (un boceto, una foto, un mapa de otra app).
- **Lienzo.** Grande (4.096), apaisado, vertical, enorme (8.192), pequeño o **infinito**; papeles (pergamino, papel,
  crudo, viejo, gris, noche, transparente) con grano. Mover, acercar y girar con dos dedos; con el lápiz, el lápiz dibuja y
  los dedos mueven (la palma no pinta). Barra de tamaño y opacidad a la izquierda, deshacer y rehacer (60 pasos).
- **Territorios.** Dibujas las fronteras y tocas dentro de cada zona para decir de quién es (o lo pintas, o lo quitas).
  Imperios, reinos, principados, ducados, condados, marcas, provincias, repúblicas, ciudades-estado, tribus…, cada uno
  con nombre, color y de quién depende. Se ven con un velo de su color y su borde; se puede colorear por imperios, por
  reinos o todo. Su nombre se escribe solo en su sitio (más grande cuanto más grande y más alto en la jerarquía) y se
  puede mover, girar, curvar y escalar. Su superficie en km².
- **Encima del dibujo.** Lugares (capital, ciudad, villa, aldea, puerto, castillo, fortaleza, templo, mina, ruinas…),
  rótulos (con letra, tamaño, espaciado, giro y curva), rutas (camino, calzada, sendero, ruta por mar, frontera, viaje con
  flecha) con su largo, la leyenda (imperios y reinos, tipos de lugar y escala), escala, norte, cuadrícula en km y regla.
- **Taller.** Dibujas un elemento suelto (una montaña, un árbol, un castillo, una rosa de los vientos), lo guardas en tu
  biblioteca y lo pones en el mapa tantas veces como quieras (y lo mueves, giras, escalas y volteas).
- **Mundos.** La portada, como en la familia: el mapa en el que estás y tus mundos, cada uno con varios mapas
  independientes que luego se pueden **unir** (a la derecha, izquierda, encima o debajo; capas, territorios, lugares y
  rótulos van a su sitio).
- **Crónica.** La enciclopedia de cada mundo: reinos e imperios, personajes, ciudades y lugares, regiones, pueblos,
  historia, religiones y otros, con sus campos. Los territorios y lugares del mapa salen solos; su ficha enseña lo que el
  mapa sabe (superficie, de quién dependen, qué tienen dentro) y lleva al mapa.
- **Familia.** La cuenta de siempre: si ya has entrado en otra app de la familia, ATLAS entra sola (y si entras aquí, se la
  da a las demás). Los mapas se suben a la cuenta (ligados a tus novelas de Nova, con la lámina para el visor de los
  escritos) y se bajan en otro dispositivo. Se actualiza sola desde «versiones» de tu Google Drive.
- **Exportar** el mapa entero en PNG (a Imágenes/ATLAS).

Compilar: `./gradlew :app:assembleRelease` (JDK 17, SDK 35). Pruebas: `./gradlew :app:testDebugUnitTest` (Robolectric;
`-Dcapturas=<carpeta>` guarda capturas de las pantallas y del mapa).

# Historia de la versión de Godot (hasta la 0.15.0)

## 0.15.0

- **Portada, como en la familia.** ATLAS abre en PORTADA (la primera pestaña): el mapa en el que trabajas en grande
  (su lámina sobre negro con el paspartú de papel), «AHORA DIBUJAS · <mundo>», su nombre, sus cifras y SEGUIR CON EL MAPA;
  al lado, el mundo con su nombre (editable), sus mapas (miniatura, nombre en serif, tamaño, lugares, reinos, fecha;
  ABRIR) y los otros mundos.
- **Mundos con varios mapas.** Un mundo agrupa mapas independientes (otra región, otra época, el plano de una ciudad…):
  + NUEVO MAPA EN ESTE MUNDO (hereda sus escritos). Los mapas de antes son cada uno su propio mundo. El nombre del mundo
  vale para todos sus mapas.
- **Unir mapas.** UNIR AL ABIERTO → al este, oeste, norte o sur: los dos mapas en uno nuevo del mismo mundo (los de antes
  no cambian). Los reinos y las regiones del que se une se renumeran (en la capa, en la GPU) para no chocar; lugares,
  caminos, rutas y relaciones van a su sitio. Hasta 8.192 px de lado; los infinitos no se unen.

## 0.14.1

- **Escala.** Barra de escala en el mapa 2D (abajo a la izquierda, junto al norte), con una medida redonda según el zoom;
  «≈» si la escala aún no está ajustada. Se ajusta en Mundo → ESCALA (el ancho del mapa en km) o calibrando un viaje en
  Viajes (es la misma medida). Sin ajustar, 1 km por píxel.
- **Cuadrícula.** Botón CUADRÍCULA sobre el mapa: casillas de un lado redondo (1, 2, 5… km) según el zoom, más marcadas
  cada cinco, y abajo cuánto mide cada casilla y su superficie («CASILLA 200 KM · 40.000 KM²»). Se recuerda.
- **Extensión de los reinos.** En Política, cada reino en la lista con su superficie y, en su ficha, la extensión (los
  imperios, con la de sus reinos y la propia). Se cuenta en otro hilo sobre el territorio a 512 px.

## 0.14.0

- **Mapas vinculados con escritos.** En Mundo → Cuenta de la familia, ESCRITOS DE ESTE MAPA: un mapa puede ir con varias
  obras de Thot/Nova (una saga que comparte mapa). La ficha del mapa en la cuenta lleva `obras` (ids separados por comas;
  `obra` sigue siendo la principal), `lug` (los lugares: nombre, tipo y posición) y `lam`, la **lámina**: el mapa 2D
  entero con sus rótulos a 3.072 px en WebP, en tu Drive al lado del mapa, para el visor de solo lectura de los escritos
  (lo hace Familia-Revista). Al subir a mano se rehace siempre; sola, como mucho cada 10 minutos.
- **Fluidez.** Sin tirones al terminar un trazo ni al autoguardar: el relieve pequeño de las cifras y la miniatura se
  mantiene al día por zonas (antes se reducía el relieve entero cada vez, ≈100 ms con 4.096 px), la miniatura se hace en
  el hilo de guardado y solo se copian las capas o trozos que han cambiado. El fundido de biomas se precalcula en una
  textura (una muestra por píxel en vez de 13). Los trazados de las ciudades se calculan una vez.

## 0.13.0

- **Mundos infinitos.** Nuevo mundo → tamaño INFINITO. La app trabaja sobre una ventana de 4.096 px (con todos los
  pinceles, el 2D y el 3D de siempre) que se mueve por un mundo sin bordes guardado en trozos de 1.024 px: cuando la
  vista se acerca al borde, la ventana se recoloca sola (guarda los trozos que has tocado, trae los guardados y genera
  los nuevos con las coordenadas del mundo, así que todo encaja). Continentes y océanos sin fin (siempre hay tierra
  donde empiezas); con DIBUJAR A MANO, océano sin fin para dibujar costas donde quieras. Lugares, caminos y rutas se
  quedan en su sitio del mundo. Sin marco y sin poder alejarse más de media ventana: nunca se ve dónde acaba. Solo se
  guardan los trozos tocados (lo demás lo vuelve a hacer igual el generador); los trozos viajan con el mapa a la cuenta
  y se copian al duplicarlo. Al recolocarse, el historial de deshacer empieza de nuevo.
- **Interfaz como el resto de la familia (dirección C).** Cabecera negra con la fila pequeña (+ NUEVO MUNDO en el
  acento, deshacer, rehacer, encuadrar · mapa · fecha) y el nombre en papel con el punto del acento; pestañas sobre
  papel con la elegida en bloque del acento, su número en el acento y el filete de tinta debajo; Bricolage con tamaño
  óptico 48 (como pide la familia); listas (biomas, mis mapas) en Fraunces, la serif de la familia, con raya fina y
  barra del acento en la elegida; mesa y fondo del 3D en papel hondo en vez de casi negro.

## 0.12.3

- **Arreglo: rayas rectas (surcos) en el relieve generado, en el móvil.** El ruido del terreno elegía el valor de cada
  punto de la rejilla con un hash de coma flotante (`fract(p * 123.34 …)`); el compilador de la GPU del móvil reordena
  esas cuentas y el mismo punto salía con valores distintos según la casilla desde la que se calculaba: escalones
  rectos en los bordes de casilla, en varias direcciones (cada octava va girada), guardados en el mapa (se veían en 2D
  y en 3D). Reproducido simulando ese reordenamiento. Ahora el azar por casilla se calcula con enteros de 32 bits
  (`shaders/ruido.gdshaderinc`), exacto en cualquier GPU, en el generador, el relleno por contorno, los pinceles de
  relieve y biomas, y el ruido del 2D y del 3D. Los mundos generados a partir de ahora son distintos para la misma
  semilla.
- **Mundo → QUITAR RAYAS DEL RELIEVE**, para los mapas ya hechos: busca escalones bruscos (un salto entre dos píxeles
  mucho mayor que la pendiente a los lados) a varias escalas y suaviza solo ahí; se puede deshacer.
- (0.12.2 quitó también los artefactos de las sombras, que no eran la causa de las rayas.)

## 0.12.2

- **Arreglo: cortes rectos y triángulos en el 3D (en el móvil).** Eran artefactos de las sombras del sol: venían con la
  configuración de serie (cuatro tramos en cascada hasta 100 unidades para un mundo de 12, mapa de 16 bits y 2.048 px en
  móvil), y en la GPU del móvil salían como bandas y triángulos en el agua y líneas rectas cruzando el relieve. Ahora hay
  un único mapa de sombras ajustado a lo que se ve (sin cortes entre tramos), de 4.096 px y 32 bits, con más margen y un
  poco de suavizado. Y botón CON SOMBRAS / SIN SOMBRAS en Relieve 3D (se recuerda en el dispositivo).

## 0.12.1

- **La firma de la familia la pone Familia-Revista.** ATLAS compila siempre la versión final (no la de depuración) y la
  publica en `releases/latest/download/ATLAS.apk` (con `ATLAS.json`); Familia-Revista, que guarda la clave, la vuelve a
  firmar y la sube a Drive. Ver `docs/FIRMA-Y-FAMILIA.md`.

## 0.12.0

- **Caminos dibujados, con cuatro texturas.** En Lugares → CAMINOS, el lápiz dibuja un camino de un tirón: SENDERO
  (tierra; a trazos en el mapa), CAMINO (grava; una línea), CALZADA (adoquín; dos líneas con el papel dentro) y CALZADA
  IMPERIAL (losas con juntas; ancha, con su piedra y puntos en medio). En 3D cada uno pinta su suelo y no salen árboles
  encima. Tocar un camino lo elige para cambiarle el tipo o quitarlo; todo se deshace y se guarda con el mapa (y viaja a
  la cuenta). Las calles de las ciudades van en tierra y las plazas en adoquín, con la misma máscara.
- **Los caminos acortan los viajes:** cada paso por un camino cuesta menos (sendero ×0,85, camino ×0,75, calzada ×0,65,
  imperial ×0,55), así que las rutas de Viajes que van por ellos salen más rápidas.

## 0.11.0

- **Ciudades por tamaño, generadas solas.** Aldeas, pueblos, ciudades, capitales y puertos tienen un deslizador de
  TAMAÑO (1-10) en Lugares: de una aldea de 3 casas a una capital de casi 300 edificios. El trazado se genera según tipo y
  tamaño: calles que salen de la plaza (más cuanto más grande), rondas en anillo, casas en fila mirando a la calle, los
  edificios especiales (mercado, taberna, herrería, iglesia, cuartel…) junto a la plaza, muralla irregular con una
  puerta en cada calle y torres (capitales desde el 3, ciudades desde el 4, pueblos muy grandes), arrabales fuera de la
  muralla y molinos y aserraderos en las afueras. Puedes hacer un pueblo enorme o una capital pequeña. Lo mismo en 2D
  (al acercarte se ve la planta: calles, plaza, manzanas y muralla) y en 3D (con las calles de tierra y la plaza
  empedrada pintadas en el suelo). Lo que caería en el agua no se construye. En 3D, cada modelo va en una MultiMesh: una
  capital grande se monta en menos de 0,1 s.
- **Fundido entre biomas.** Los biomas se mezclan en la linde: los colores en 2D, el suelo texturizado en 3D (hasta 7
  muestras, cada bioma distinto se texturiza una vez) y los árboles (en el borde el bosque se aclara y las especies de los
  dos lados se mezclan, en 2D y en 3D). Deslizador FUNDIDO ENTRE BIOMAS en Biomas (se guarda con el mapa; a cero, linde
  nítida).
- **Valles, cañones y acantilados sin escalones.** El cañón ya no talla cuatro terrazas: fondo con río, talud, pared casi
  vertical de una vez y cornisa redondeada, con barrancos (el pie de la pared entra y sale). El valle sube en curva suave
  sin arista ni al pie ni en el borde, y su anchura ondula. El ACANTILADO ya no hace rellanos: donde hay desnivel recoge
  la ladera en una sola pared (deslizador PARED VERTICAL), decidida con la altura suavizada para no abrir hoyos. En 3D, el
  sombreado por caras (low-poly) queda solo para las cumbres (en laderas suaves sus filas parecían peldaños), los estratos
  de las paredes son bandas suaves y la malla tiene más vértices (uno cada ~3 px del mapa, hasta 900 por lado).
- **Firma con el secreto de la familia.** El workflow acepta el mismo secreto `FIRMA_B64` que Familia-Revista (ver
  `docs/FIRMA-Y-FAMILIA.md`). Mensaje para el Claude de Familia-Revista en `docs/MENSAJE-PARA-FAMILIA-REVISTA.md`.

## 0.10.1

- **Arreglo: los botones del panel no respondían en la tablet** (en vertical y en horizontal). El filtro táctil del panel
  (desde la 0.7.0) reenviaba el toque en unidades de la interfaz y no en píxeles de la pantalla; con escala 1,5 o 2 caía en
  otro sitio. Ahora se comprueba con pantallas escaladas (1200×1920 y 2560×1600): botones, desplazamiento y deslizadores.


## 0.10.0

- **Los mapas de las novelas, en la cuenta de la familia**: Mundo → «Cuenta de la familia».
  - Se entra con el usuario y la contraseña de Polaris y Nova (una vez; la sesión se guarda cifrada en el dispositivo).
  - Cada mapa se enlaza con una de tus novelas de Nova («Novela de este mapa» y «Para la novela» al crear uno) y, si aún tenía
    su nombre de serie, toma el de la novela («Mapa de …»).
  - Al guardar, unos segundos después, el mapa sube solo: el archivo `.atlas` a tu Google Drive (`Familia/atlas/`, con las
    claves de Drive que ya pusiste en Polaris), la miniatura a `familia_img` y la ficha a `familia/atlas/<mapa>` con el
    contrato de la familia (campo a campo con `m/<campo>`, `u` y `familia_sello/atlas`; borrar es poner `b`).
  - «Mapas en la cuenta»: los mapas de tus otros dispositivos, con su novela; se bajan y se abren desde ahí.
  - Probado contra el emulador oficial de Firebase con las reglas de `Familia-Revista/nube/reglas.json` y un Google Drive de
    pruebas.
- **Entrar sola desde Polaris**, pendiente de dos pasos que están en `docs/FIRMA-Y-FAMILIA.md`: la clave de la familia como
  secretos del repositorio y el parche de `Familia-Revista` (`docs/familia-revista-atlas.patch`).


## 0.9.0

- **Contorno que se rellena**: con «Contorno» (en el panel o en la barra rápida sobre el mapa) dibujas el borde con el lápiz
  y al soltar se rellena lo de dentro.
  - Vale para tierra, mar, lago, pantano, biomas, regiones y reinos.
  - La costa pasa exactamente por donde dibujas (comprobado: ±1 px) y se suaviza a lo largo del trazo.
  - Si el contorno se cruza consigo mismo, se rellena igual.
  - Se deshace de una vez.
- **Dibujar el mundo a mano**: Mundo → Nuevo mundo → «Dibujar a mano». Empieza con un mar vacío, la herramienta Tierra en
  modo Contorno, y el lienzo **crece solo** (hasta 8.192 px) cuando dibujas tierra junto a un borde. Se puede apagar.
- **Imperios que contienen reinos**: «Pertenece a» en cada reino (sin ciclos).
  - La frontera exterior lleva el color del imperio y las de dentro, una línea fina a trazos.
  - El nombre del imperio va más grande sobre todo su territorio.
  - La lista de reinos se ve en árbol.
  - Las relaciones de un imperio valen para sus reinos.
- **Lagos y pantanos** como herramientas de relieve (a pincel o por contorno). El lago deja el fondo bajo el agua con orillas
  suaves; el pantano, la tierra a ras del agua con charcas, y pinta el bioma pantano.
- Interfaz:
  - Barra rápida Pincel/Contorno sobre el mapa y avisos breves (lienzo ampliado, errores de guardado…).
  - Botones de al menos 40 px de alto.
  - El panel ya no se desborda con nombres largos.
- **Firma fija**: si el repositorio tiene los secretos `ATLAS_KEYSTORE_BASE64`, `ATLAS_KEYSTORE_PASSWORD`,
  `ATLAS_KEY_ALIAS` y (si es distinta) `ATLAS_KEY_PASSWORD`, el APK sale en release firmado con esa clave. Si no, con una de
  depuración nueva, como hasta ahora. El paquete pasa a ser `com.gonzalo.atlas`, como el resto de la familia.
- **Arreglo importante** (ya venía en la 0.8.0): tras abrir un mapa guardado, ampliar el lienzo o cambiar la precisión, lo que
  se pintaba se guardaba con valores erróneos (un lienzo nuevo que no se había borrado nunca aplicaba la conversión sRGB).


## 0.8.0

- **Se guarda solo**: unos segundos después de cada cambio, al salir de la app y antes de abrir otro mapa o crear uno
  nuevo. Al abrir ATLAS vuelve el último mapa.
  - Cada mapa va en su carpeta de `user://mapas/` (relieve y capas comprimidas con zstd, en otro hilo para no congelar la
    app; se escribe en `.tmp` y se cambia al final, así que un cierre a medias no rompe el mapa).
  - Mundo → «Este mapa» (nombre, guardar ahora, duplicar) y «Mis mapas» (abrir y borrar, con miniatura del relieve).
- **Relaciones entre reinos, en sus fronteras comunes**: alianza (dorada), comercio (verde azulado a trazos), tregua (blanca a
  trazos), guerra (rayada en rojo y negro) y vasallaje (morada). Se eligen en el editor de cada reino, con leyenda, y se deshacen.
- **Zonas en conflicto**: cuatro tipos de región nuevos (zona en conflicto, frente, asedio, tierra de nadie). Llevan rayado rojo,
  borde rojo siempre visible y el nombre en rojo con espadas cruzadas.
- **Viajes** (sección nueva):
  - Tocas etapas en el mapa (los lugares atraen la ruta) y da distancia y tiempo a pie, a caballo, en carro o en barco.
  - Cuenta las cuestas, la alta montaña y el agua (y al revés en barco).
  - Calibrado: marcas un viaje que conozcas y dices cuánto dura («3 días a pie»); opcionalmente, cuántos km mide.
  - Las rutas se guardan con el mapa.
- **Modo vertical**: la app gira con el dispositivo. En vertical el panel va abajo a lo ancho, la interfaz se calcula sobre
  800×1280 (el texto mide lo mismo) y la cabecera se compacta.
- **Mapas más grandes**: nuevos tamaños «Gigante» (6.144 px) y «Colosal» (8.192 px), y ampliar lienzo hasta 8.192 px. Medido
  aquí, un mapa de 8.192 tarda ~6 s en crearse, ~2,5 s en guardarse y ocupa ~36 MB.


## 0.7.0

- El 3D se dibuja a la resolución real de la pantalla (antes a la mitad y estirado en tablets): era el «titileo» al alejarse.
  MSAA 4× con protector (si una entrada en 3D con MSAA se cuelga, el siguiente arranque lo apaga), filtrado anisótropo y malla
  de hasta 768 divisiones.
- Mapa 2D sin parpadeo al alejarse: el sombreado mide la pendiente a la escala del zoom y las curvas de nivel se desvanecen
  cuando se juntan.
- Rótulos 2D que se adaptan al zoom, con prioridad y sin solapes (cada nombre prueba cuatro posiciones). Los reinos llevan una
  pestaña de su color, también en 3D.
- Panel lateral táctil: el arrastre vertical desplaza siempre (también empezando sobre un botón) y ya no mueve los deslizadores.
- Cañón con cauce de agua, fondo seco y paredes escalonadas; estratos de colores en las paredes 3D y hachures a tinta en 2D.
- 20 texturas de suelo a 1.024 px (4 nuevas de Poly Haven: hierba alpina, hierba rala, guijarros y pared de roca).

## 0.6.0

- **Suelos con textura en el 3D**: 16 texturas CC0 de [Poly Haven](https://polyhaven.com) en un `Texture2DArray` (comprimido
  en GPU: ETC2 en Android), en `assets/terrain/`:
  - hierba, hierba seca, hojarasca, agujas de pino, suelo de bosque, arena, roca con musgo, nieve, barro, tierra roja, salar
    agrietado, suelo volcánico, tierra de labor, grava y roca.
  - Cada bioma tiene su suelo y un segundo que se mezcla con ruido; arena en las orillas y lindes irregulares entre biomas.
  - Cada textura se muestrea a dos escalas para que no se note la repetición.
  - Selector «Suelo: texturas / liso» en el panel 3D, por si el móvil no da para más.
- **Fantasía en el 3D**, siempre con colores vivos aunque el 2D vaya en Editorial o Pergamino: agua turquesa y azul hondo, hierba
  verde, más saturación y contraste en el suelo y las hojas con los colores puros del bioma.
- **Montañas low-poly**, como los modelos:
  - Sombreado por caras (sin las vetas de antes).
  - Altura suavizada en el vértice para que las crestas no tiemblen; malla de 300 divisiones.
  - Roca cálida con paredes más oscuras y casquetes de nieve de borde nítido.
- **Nombres en 3D sin amontonarse**: prioridad (capitales, reinos, regiones, lugares) y fuera los que se solapan. De lejos se ven
  los importantes y al acercarte, todos.


## 0.5.0

- **Nombres con placa detrás**, en el estilo de la familia (rectángulos duros, papel y tinta):
  - Capitales: placa de tinta con letra de papel.
  - Resto de lugares: placa de papel con filete de tinta, y un halo de papel detrás del símbolo.
  - Reinos y regiones: banda de papel translúcida (rotada con el texto en las regiones).
  - En 3D, las mismas placas con una línea guía hasta el sitio.
- **Ciudades nuevas en 3D** con el [KayKit Medieval Hexagon Pack](https://github.com/KayKit-Game-Assets/KayKit-Medieval-Hexagon-Pack-1.0)
  (Kay Lousberg, CC0):
  - Castillo, iglesia, taberna, mercado, herrería, cuartel, molinos, pozo, aserradero, mina, torres, murallas con puerta, ruinas,
    tiendas de campaña, banderas, cajas y barriles.
  - Cada lugar lleva los colores de su reino (el más parecido de los cuatro del pack) y cada tipo tiene su composición. La capital
    tiene castillo, iglesia, mercado, taberna, herrería, cuartel, diez casas, pozo y muralla con puerta y torres; el castillo,
    muralla y torre de catapulta; la aldea, casas y molino; la batalla, tiendas, banderas y una catapulta…
  - Cada edificio se asienta en la altura del terreno de su sitio, sin pisarse con los demás, y alrededor de cada lugar no hay
    árboles.
- **Más variedad de vegetación**:
  - Árboles sueltos de KayKit.
  - Del [Stylized Nature MegaKit](https://opengameart.org/content/stylized-nature-megakit) de Quaternius (CC0): helechos,
    flores, hierba alta, tréboles, arbustos con flor, setas, rocas y árboles protagonistas (retorcidos en el bosque encantado,
    muertos en el bosque muerto, pinos y árboles grandes repartidos). Estos son 20-50 veces más pesados que los de Kenney y van
    con tope por modelo. Sus texturas se han reducido a 512 px, sin mapas de normales, y con los bordes transparentes
    rellenados para que no salgan halos blancos.
- Arreglos en 3D:
  - Árboles y edificios ya no reciben la sombra direccional, que a esa escala dejaba motas.
  - Fuera `tree_default_fall` de Kenney, que tiene caras solapadas (rayado al alejarse).
  - Fuera los campos de trigo hexagonales, que parecían monedas.
  - Las copas oscuras salen más claras.
- El APK crece unos 18 MB por los modelos nuevos. Licencias en `assets/*/License.txt`.


## 0.4.0

- **Bosques de verdad en 2D**: cada bosque con su árbol, a tinta y con luz y sombra en la copa (del lado del sol):
  - caducifolio de varios lóbulos, conífera de dos pisos, selva (con alguna palmera), palmera, acacia, abedul (tronco blanco),
    arbusto, árbol en flor, manglar (con raíces), seta gigante, cristales y árbol seco;
  - bosque mixto (coníferas y caducifolios) y bosque otoñal (cada árbol entre ocre y rojo).
  - Los árboles se solapan como en un mapa dibujado (los de delante tapan a los de detrás) y hay muchos más.
  - El número se adapta al zoom: de lejos se ve la masa del bosque y, al acercarte, aparecen más árboles, más pequeños.
- **29 biomas** (cuatro nuevos: bosque otoñal, bosque de abedules, palmeral y bosque mixto).
- **Árboles y edificios en el relieve 3D**, con modelos CC0 de Kenney ([Nature Kit](https://kenney.nl/assets/nature-kit),
  [Castle Kit](https://kenney.nl/assets/castle-kit) y [Fantasy Town Kit](https://kenney.nl/assets/fantasy-town-kit), en
  `assets/kenney/`, con su `License.txt`):
  - Pinos, robles, palmeras, abedules, arbustos, cactus, setas y rocas según el bioma. Las hojas llevan el color del bioma y del
    estilo del mapa (no el turquesa del kit).
  - Castillos y torres del Castle Kit; cascos de ciudades, pueblos y aldeas con casas; templos, puertos, ruinas, minas y batallas.
  - Densidad: sin árboles, pocos, normal o muchos (hasta 16.000). Un `MultiMeshInstance3D` por modelo.
- **Nombres en 3D**: lugares, regiones y reinos rotulados encima del relieve, siguiendo a la cámara.
- **Regiones con nombre** (sección nueva): «+ Nueva región», tipo, nombre (p. ej., «Bosque del Cosmos») y pintas dónde está.
  - 21 tipos: bosque, selva, montes, sierra, colinas, desierto, llanura, pantano, valle, meseta, tierras, isla, península, cabo,
    mar, océano, lago, bahía, golfo, estrecho y río.
  - Al pintarla puede pintar también su bioma: un bosque pinta bosque de serie; se elige cualquiera o ninguno.
  - El nombre se rotula en cursiva a lo largo de la zona (azul si es agua) y el contorno discontinuo solo se ve al editar.
  - Un trazo que pinta región y bioma se deshace de una vez.


## 0.3.0

Cinco secciones en la banda de tinta, cada una con su panel: **Relieve · Biomas · Político · Lugares · Mundo** (con la cuenta de
reinos y lugares al lado, como las hermanas).

- **Relieve**: además de Tierra, Cordillera, Mar y Río,
  - **Valle**: baja la tierra hasta el río; el cauce queda bajo el agua y las orillas, secas justo por encima, suben suaves hasta
    el terreno. Repasar ensancha la llanura del río sin inundarla.
  - **Cañón**: cauce hondo con paredes casi verticales.
  - **Suavizar**: redondea costas, cauces y picos.
  - **Acantilado**: rellanos planos y paredes (eliges cuántos escalones).
  - **Meseta**: aplana a la altura del punto donde empiezas.
  - Cada herramienta dice qué hace debajo de los botones.
- **Biomas** (25, cada uno con su color y su símbolo): pradera, bosque, bosque viejo, taiga, selva, sabana, estepa, desierto,
  desierto de roca, tierras rojas, tundra, glaciar, pantano, manglar, brezal, monte bajo, cultivos, volcánico, salar, bosque en
  flor, bosque encantado, bosque de cristal, bosque de hongos, bosque muerto y tierras malditas. Se dibujan a tinta: árboles,
  coníferas, selva, acacias, hierba, dunas, pantano, grietas, parcelas, cristales, hongos, hielo y árboles secos. Las lindes
  son orgánicas y los colores cambian con el estilo (Editorial, Pergamino, Fantasía). «Automático» los borra.
- **Político**: reinos con nombre (inventado, o el tuyo), tipo (reino, imperio, república, ducado, condado, principado, califato,
  teocracia, clanes, liga, tribus, marca) y color heráldico. Pintas su territorio; las fronteras salen solas donde se tocan, con
  una banda del color del reino. El nombre («IMPERIO DE KARTHMOR») va en el centro del territorio sin tapar las capitales.
  Borrar un reino borra su territorio (y se puede deshacer).
- **Lugares**: capital, ciudad, pueblo, aldea, castillo, puerto, templo, torre, ruinas, mina y batalla, cada uno con su símbolo y
  un nombre inventado que se puede cambiar. Se tocan para editarlos y se arrastran para moverlos. Los nombres pequeños aparecen al
  acercarte, como en un atlas.
- **Mundo**:
  - Mundo nuevo de 1.024, 2.048, 3.072 o 4.096 px de lado mayor, cuadrado, 3:2, apaisado 2:1 o vertical 2:3, empezando con un
    continente o con océano vacío.
  - **Ampliar lienzo** hacia cualquier lado (la mitad más de mar, hasta 4.096 px).
  - Mar y sol, estilo, cifras y calidad.
  - Lo que borra trabajo pide un segundo toque.
- **Calidad**:
  - El mapa de 2.048 px por defecto (antes 1.024).
  - **Alta precisión**: el relieve se guarda en coma flotante de 16 bits (`use_hdr_2d` en el SubViewport), sin escalones al
    ampliar.
  - Si un arranque con alta precisión no llega a completarse (por ejemplo, porque la GPU se cuelga), el siguiente vuelve solo a
    8 bits y lo avisa en Mundo → Calidad. Se puede volver a probar.
  - Zoom hasta ×16.
- **Historial único** para todo (trazos de relieve, biomas y reinos, reinos y lugares). Guarda solo la zona tocada de cada trazo
  (40 pasos, hasta 96 MB).
- **3D**: biomas y reinos también en el relieve, y mapas no cuadrados.

### Arreglos

- Si el lápiz mandaba varios movimientos en el mismo fotograma, solo se pintaba el último y quedaban huecos. Ahora se pintan
  todos.
- El último trozo de cada trazo se perdía (se escondía el pincel antes de dibujarse).
- Al terminar un trazo ya no se lee el mapa entero de la GPU: solo la zona tocada.


## 0.2.0

- **La cara de la familia («C»)**: las mismas letras que las hermanas (Bricolage Grotesque ExtraBold para el nombre, los títulos y las
  cifras; Inter para lo demás, ambas OFL, en `fonts/`), papel `#F8F0D4` y tinta negra (los de `Familia-Revista`, noviembre de 2026).
  Cabecera de papel con «ATLAS.» y su punto del acento, enlaces en versalitas (+ NUEVO MUNDO · DESHACER · REHACER · ENCUADRAR), el número
  del mundo y la fecha («MUNDO Nº 0042 · 23.11.26») y «VER RELIEVE 3D →» en un bloque del acento. Debajo, la banda de tinta con la
  herramienta elegida en un bloque del acento.
- **Panel a la derecha** con la rejilla dura de la familia: bloques de cifras con borde de 3 px (el primero en el acento, el tercero en el
  azul de la familia), títulos en grotesca y deslizadores con tirador cuadrado.
  - **Pincel**: tamaño y fuerza (la fuerza antes no se podía cambiar).
  - **Relieve** (en 3D): exageración vertical.
  - **Mar y sol**: nivel del mar en vivo (2D y 3D) y de dónde viene la luz (NO, SE…), que mueve el sombreado del mapa y el sol del 3D.
  - **Estilo del mapa**: Editorial · Pergamino · Fantasía, como filtros (antes era un botón que rotaba sin enseñar las opciones).
  - **Este mundo**: % de tierra, % de mar y trazos. Se cuentan al terminar cada trazo sobre una copia de 128 × 128 del heightmap.
- **Rehacer**, y Deshacer / Rehacer se apagan cuando no hay nada que hacer.
- **El mapa en un paspartú** de papel con filete de tinta, la flecha del norte, la etiqueta de zoom y el **anillo del pincel** mientras
  dibujas (con «+» si suma y «−» si talla).
- Cada «Nuevo mundo» tiene su número (la semilla) y deja deshacer, rehacer y trazos a cero.

### Arreglos

- **El trazo caía por encima del dedo.** Las posiciones de `gui_input` son locales al `Workspace` y se trataban como globales: pintaba
  desplazado la altura de las barras (al tocar el centro del mapa pintaba en `y = 321` de 1024 en vez de `512`). Lo mismo con el centro
  del pellizco.
- **El antipalma no funcionaba en Android.** Godot emula ratón desde el táctil (`emulate_mouse_from_touch`, activo por defecto) y esos
  clics empezaban a pintar al instante y seguían pintando durante el pellizco de dos dedos. Ahora se ignoran los eventos con
  `device == InputEvent.DEVICE_ID_EMULATION`; el trazo empieza tras los 40 ms donde se apoyó el lápiz.
- **El 3D salía quemado a blanco.** Tres causas, medidas una a una: tonemap Filmic con `white = 1` (aclaraba los medios: un gris 0,5 sin luz
  salía a 0,64), difuso Burley (a vista rasante multiplica la luz) y la luz con sombra, que en Compatibility se pinta en otra pasada en
  espacio sRGB y hay que bajarle la energía (lo dice la documentación de Godot 4.7, «3D lights and shadows»). Ahora: tonemap lineal,
  Lambert, especular bajo, luz 0,4 y ambiente 0,25, con las sombras puestas. Fondo del 3D del color de la mesa.
- **Costa y curvas de nivel con ruido**: el heightmap es de 8 bits; el mapa usa ahora la altura suavizada (núcleo 1-2-1 con las mismas 9
  muestras del Sobel) para la costa, los colores y las curvas.
- **Mundo inicial menos nevado**: las cordilleras solo donde una máscara de baja frecuencia lo permite (cadenas, no un macizo blanco).

## Cómo actualizar el APK en GitHub

1. Haz push a `main` (o lanza el flujo a mano).
2. **Actions → Compilar ATLAS. Android APK** y descarga `ATLAS-android-apk`.
3. Desinstala la versión anterior en Android e instala el nuevo `.apk`.
