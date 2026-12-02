#cursor = conexion.cursor()

# A
#cursor.execute("SELECT nombre, stock FROM productos WHERE id = %s", (2,))
#fila = cursor.fetchone()
#print(fila)
##print(fila[0])

# B
#cursor.execute("SELECT * FROM productos WHERE id = %s", (99,))
#print(cursor.fetchone())

# C  ← trampa del Tema 2c
#cursor.execute("SELECT nombre FROM productos WHERE categoria_id = %s", (1,))
#filas = cursor.fetchall()
#print(len(filas))
#print(filas)

# D
#cursor = conexion.cursor(dictionary=True)
#cursor.execute("SELECT nombre, stock FROM productos WHERE id = %s", (3,))
#fila = cursor.fetchone()
#print(fila["stock"])

# E
#cursor = conexion.cursor()
#cursor.execute("UPDATE productos SET stock = 0 WHERE categoria_id = %s", (1,))
#conexion.commit()
#print(cursor.rowcount)

# F  ← ¿qué está mal?
#cursor.execute("SELECT * FROM productos WHERE id = %s", (2))

# G
#cursor.execute("DELETE FROM productos")
#conexion.commit()
#cursor.execute("SELECT COUNT(*) FROM productos")
#print(cursor.fetchone())