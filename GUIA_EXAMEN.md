# Guía rápida · Kotlin + Compose + Navigation 3

## Arranque y organización
Abre uno de los dos proyectos (no la carpeta contenedora). Usa las dependencias de tu entorno de clase. Si el examen exige proyecto nuevo, copia solo los patrones necesarios, adapta package, nombres y tipos. No copies dos clases homónimas. Los proyectos tienen applicationId distintos y pueden coexistir. Sincroniza Gradle y ejecuta antes del examen; sin conexión necesitarás dependencias y SDK ya instalados/cargados.

## Mapa de archivos — qué tocar según el enunciado
| Piden | Archivo(s) | Patrón |
|---|---|---|
| Datos de un elemento | Inventario.kt | data class, lista inicial, val, copy |
| Pintar tarjeta | InventarioCard.kt | Card, Column, Row, Text |
| Listado, resumen, vacío | InventariosScreen.kt | Scaffold, LazyColumn, item, items, isEmpty |
| Filtro, buscador | UiState, ViewModel, Route, Screen | Boolean/String, update/copy, callback, filter |
| Modificar stock/favoritos | ViewModel + Route + Screen + Card | map, comparar id, copy, conservar else |
| Eliminar | ViewModel + callback | filter { it.id != id } |
| Añadir | ViewModel + formulario + navegación | lista + elemento, ID único, validación |
| Navegar | Destinations, Navigator, Screen, Route | NavKey, entry, backStack.add, callback |
| Detalle con ID | DetalleNav, Navigator, Factory, DetalleVM, DetalleScreen | data class, find, factory, viewModel por entry |
| Carga/error/reintentar | Repository, ViewModel, UiState, Route, Screen | suspend, launch, try/catch/finally, when |
| Barra inferior, efectos, async | PatronesExtra.kt (avanzado) | ejemplos independientes, conectar según enunciado |

## Orden recomendado si el examen empieza de cero
1. Modelo + datos. 2. Card y Screen básica. 3. UiState + ViewModel + Route; cambia MainActivity a Route. 4. Filtros/callbacks y acciones. 5. Navegación; MainActivity pasa a Navigator. 6. Extras solicitados. Ejecuta tras cada bloque. Si no pide Repository/Factory no los añadas.

## Chuletas de sintaxis
- `val` no se reasigna; `var` sí. `data class` genera `copy`.
- `list.filter { it.stock > 0 }` selecciona elementos; `map` transforma y conserva número de elementos; `find` devuelve uno o null; `count { it.stock == 0 }` cuenta; `sumOf { it.stock }` suma.
- Filtro opcional: `lista.filter { if (soloDisponibles) it.stock > 0 else true }`.
- Búsqueda: `it.nombre.contains(busqueda, ignoreCase = true)`; usa `&&` para combinar.
- Estado local: `var texto by remember { mutableStateOf("") }`; `TextField(value = texto, onValueChange = { texto = it })`. Para rotación puede usarse rememberSaveable o ViewModel según requisito.
- UiState: `data class Estado(val lista: List<Item> = emptyList(), val filtro: Boolean = false)`.
- ViewModel: `private val _uiState = MutableStateFlow(Estado(lista = datosIniciales))`; `val uiState = _uiState.asStateFlow()`; `fun cambiarFiltro(valor: Boolean) { _uiState.update { it.copy(filtro = valor) } }`.
- Modificación lista: `_uiState.update { estado -> estado.copy(lista = estado.lista.map { item -> if (item.id == id) item.copy(stock = item.stock - 1) else item }) }`. Valida límites.
- Route: `val uiState by viewModel.uiState.collectAsStateWithLifecycle()`; `Screen(uiState = uiState, onPrestar = { viewModel.prestarMaterial(it) })`.
- Screen: `onPrestar: (Int) -> Unit`; `Card(onPrestar = { onPrestar(item.id) })`.
- Card: `onPrestar: () -> Unit`; `Button(onClick = onPrestar, enabled = item.stock > 0)`.
- Sin argumentos: `@Serializable data object HelpNav : NavKey`; con argumento: `@Serializable data class DetailNav(val id: Int) : NavKey`.
- Navigator: `backStack.add(DetailNav(id))`; registra `entry<DetailNav> { destino -> ... }`; volver elimina el último salvo raíz. Usa ambos entryDecorators. Si se comparte estado, crea VM fuera de entries; Factory de detalle dentro del entry.
- Factory: constructor con ID (y otras dependencias necesarias), `ViewModelProvider.Factory`, `create(modelClass)`, `return DetailViewModel(id) as T`. Adaptar del avanzado.
- Corrutinas: Repository `suspend fun ... = withContext(Dispatchers.IO) { delay(1000); datos }`; VM `viewModelScope.launch { ... }`; try/catch, repropaga CancellationException; finally quita carga. `async` da un resultado mediante `await()`; no hace falta usarlo si solo hay una consulta.
- NavigationBar: colocar en `Scaffold(bottomBar = { BarraInferior(...) })` y conectar callbacks al Navigator. `selected` debe corresponder al destino actual. No crear una segunda pila innecesaria.
- Efectos: `LaunchedEffect(clave)` al entrar/cambiar clave; `DisposableEffect` para liberar recursos. No duplicar carga que ya se hace en init.

## Errores habituales (los que aparecieron en la práctica)
- No se actualiza: Screen usa `inventarios` global en vez de `uiState.inventarios`.
- `filter` exige Boolean por elemento; map devuelve una lista, no Boolean.
- `update` exige UiState; si modificas lista, usa copy externo además del copy de elemento.
- Lista vacía no es null. `if (lista.isEmpty()) item { Text(...) }` fuera de `items`.
- `items(lista) { elemento -> ... }` e import `androidx.compose.foundation.lazy.items`.
- Callback sin ID en Card, con ID en Screen y Route; `onClick = { onDetalleClick(item.id) }`, no `onDetalleClick{item.id}`.
- `checked = uiState.filtro`, `onCheckedChange = onFiltroChange`; no asignar directamente a un val.
- Error al navegar: import de destino incorrecto o falta entry. MainActivity debe llamar al Navigator correcto.
- Si botón Material3 da error, elimina import android.widget.Button; usa androidx.compose.material3.Button.
- Scaffold: aplicar innerPadding al contenido. No meter hijos sueltos fuera de item/items en LazyColumn.

## Verificación
Base: inicial 10 unidades/1 agotado; prestar HDMI 9/2; activar filtro oculta agotados pero no altera resumen; devolver HDMI 10/1; límite 0..stockInicial; ir a ayuda y volver conserva cambios; rotación conserva filtro/stock. Avanzado: búsqueda, detalle muestra stock real, añadir/validar/eliminar, carga y reintento (simular fallo descomentando error en Repository y volver a comentar). Los ejemplos están escritos para las dependencias del ZIP original; no se ha podido ejecutar Gradle ni emulador aquí. No se garantiza cubrir requisitos no anunciados.
