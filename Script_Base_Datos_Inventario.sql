Create database SistemaInventario;
Use SistemaInventario;

create table Usuarios
(
Id_Usuario int auto_increment primary key,
Nombre varchar (100) not null,
Usuario varchar (50) not null unique,
Contraseña varchar (255) not null,
Rol varchar (50) not null
);

create table Productos
(
Id_Producto int not null auto_increment,
Nom_Producto varchar (100) not null,
Descripcion varchar (255) null,
Precio_Compra decimal (10,3) not null,
Precio_Venta decimal (10,3) not null,
Stock int not null,
Id_Categoria int not null,
Id_Proveedor int,
primary key (Id_Producto),

foreign key (Id_Proveedor) references Proveedor (Id_Proveedor),
foreign key (Id_Categoria) references Categoria (Id_Categoria)
 );

create table Categorias
(
Id_Categoria int auto_increment primary key,
Nom_Categoria varchar (100) not null,
Descripcion varchar (255) null
);


