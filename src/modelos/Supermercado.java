package modelos;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class Supermercado {
	
	private List<Producto> lstProducto;
	private List<Cliente> lstCliente;
	private List<Carrito> lstCarrito;
	
	public Supermercado(List<Producto> lstProducto, List<Cliente> lstCliente, List<Carrito> lstCarrito) {
		super();
		this.lstProducto = lstProducto;
		this.lstCliente = lstCliente;
		this.lstCarrito = lstCarrito;
	}
	
	public boolean agregarProducto(String nombreProducto, float precio) throws Exception {
        Producto prodExistente = traerProducto(nombreProducto); 
        if (prodExistente != null) {
            throw new Exception("Error, el producto " + nombreProducto + " ya existe");
        }

        int id = 0;
        if (lstProducto.size() > 0) {
            int ultimoIndice = lstProducto.size() - 1;
            Producto ultimoProducto = lstProducto.get(ultimoIndice);
            id = ultimoProducto.getIdProducto();
        }

        Producto nuevoProducto = new Producto(id + 1, nombreProducto, precio);
        return lstProducto.add(nuevoProducto);
    }

    // 2) Traer producto por nombre (para verificar duplicados)
    public Producto traerProducto(String nombreProducto) {
        int i = 0;
        boolean encontrado = false;
        Producto prodEncontrado = null;

        while (i < lstProducto.size() && !encontrado) {
            if (lstProducto.get(i).getProducto().equals(nombreProducto)) {
                encontrado = true;
                prodEncontrado = lstProducto.get(i);
            }
            i++;
        }
        return prodEncontrado;
    }

    // 3) Traer producto por id (para casos de uso posteriores)
    public Producto traerProducto(int idProducto) {
        int i = 0;
        boolean encontrado = false;
        Producto prodEncontrado = null;

        while (i < lstProducto.size() && !encontrado) {
            if (lstProducto.get(i).getIdProducto() == idProducto) {
                encontrado = true;
                prodEncontrado = lstProducto.get(i);
            }
            i++;
        }
        return prodEncontrado;
    }
    
    public boolean eliminarProducto(int idProducto) throws Exception {
        Producto prod = traerProducto(idProducto);
        if (prod == null) {
            throw new Exception("Error: No existe producto con id " + idProducto);
        }
        return lstProducto.remove(prod);
    }
    
 // ---------- MÉTODOS DE CLIENTE ----------

    public boolean agregarCliente(String cliente, long dni, String direccion) throws Exception {
        Cliente cliExistente = traerClientePorDni(dni);
        if (cliExistente != null) {
            throw new Exception("Error: El cliente con DNI " + dni + " ya existe");
        }

        int id = 0;
        if (lstCliente.size() > 0) {
            int ultimoIndice = lstCliente.size() - 1;
            Cliente ultimoCliente = lstCliente.get(ultimoIndice);
            id = ultimoCliente.getIdCliente();
        }

        Cliente nuevoCliente = new Cliente(id + 1, cliente, dni, direccion);
        return lstCliente.add(nuevoCliente);
    }

    public Cliente traerCliente(int idCliente) {
        for (Cliente cli : lstCliente) {
            if (cli.getIdCliente() == idCliente) {
                return cli;
            }
        }
        return null;
    }

    public boolean eliminarCliente(int idCliente) throws Exception {
        Cliente cli = traerCliente(idCliente);
        if (cli == null) {
            throw new Exception("Error: No existe cliente con id " + idCliente);
        }
        return lstCliente.remove(cli);
    }

    private Cliente traerClientePorDni(long dni) {
        for (Cliente cli : lstCliente) {
            if (cli.getDni() == dni) {
                return cli;
            }
        }
        return null;
    }
    
 // ---------- MÉTODOS DE CARRITO ----------

    public boolean agregarCarrito(LocalDate fecha, LocalTime hora, Cliente cliente) throws Exception {
        // Para más adelante: verificar si el cliente ya tiene un carrito abierto
        // y lanzar una excepción si no se permite duplicado.
        int id = 0;
        if (lstCarrito.size() > 0) {
            int ultimoIndice = lstCarrito.size() - 1;
            Carrito ultimoCarrito = lstCarrito.get(ultimoIndice);
            id = ultimoCarrito.getIdCarrito();
        }

        Carrito nuevoCarrito = new Carrito(id + 1, fecha, hora, cliente);
        return lstCarrito.add(nuevoCarrito);
    }

    public Carrito traerCarrito(int idCarrito) {
        for (Carrito c : lstCarrito) {
            if (c.getIdCarrito() == idCarrito) {
                return c;
            }
        }
        return null;
    }

    public boolean eliminarCarrito(int idCarrito) throws Exception {
        Carrito c = traerCarrito(idCarrito);
        if (c == null) {
            throw new Exception("Error: No existe carrito con id " + idCarrito);
        }
        return lstCarrito.remove(c);
    }
    
 // ---------- MÉTODOS DE REPORTES ----------

 // 4) Calcular total de TODAS las compras de un cliente
 public float calcularTotal(Cliente cliente) throws Exception {
     if (cliente == null) {
         throw new Exception("Error: Cliente no válido");
     }

     float total = 0;
     for (Carrito c : lstCarrito) {
         if (c.getCliente().equals(cliente)) {
             total += c.calcularTotal();
         }
     }
     return total;
 }

 // 15) Calcular total usando DNI
 public float calcularTotal(int dniCliente) throws Exception {
     Cliente cli = traerClientePorDni(dniCliente);
     if (cli == null) {
         throw new Exception("Error: Cliente con DNI " + dniCliente + " no existe");
     }
     return calcularTotal(cli);
 }

 // 16) Calcular total entre dos fechas
 public float calcularTotal(LocalDate fechaInicio, LocalDate fechaFin) {
     float total = 0;
     for (Carrito c : lstCarrito) {
         if (!c.getFecha().isBefore(fechaInicio) && !c.getFecha().isAfter(fechaFin)) {
             total += c.calcularTotal();
         }
     }
     return total;
 }

 // 17) Calcular total de una fecha exacta
 public float calcularTotal(LocalDate fecha) {
     float total = 0;
     for (Carrito c : lstCarrito) {
         if (c.getFecha().isEqual(fecha)) {
             total += c.calcularTotal();
         }
     }
     return total;
 }

 // 18) Calcular total de un mes y año
 public float calcularTotal(int mes, int anio) throws Exception {
     if (mes < 1 || mes > 12) {
         throw new Exception("Error: Mes inválido (" + mes + ")");
     }
     float total = 0;
     for (Carrito c : lstCarrito) {
         if (c.getFecha().getMonthValue() == mes && c.getFecha().getYear() == anio) {
             total += c.calcularTotal();
         }
     }
     return total;
 }

 // 19) Total entre dos fechas de un cliente
 public float calcularTotal(LocalDate fechaInicio, LocalDate fechaFin, Cliente cliente) throws Exception {
     if (cliente == null) throw new Exception("Cliente no válido");

     float total = 0;
     for (Carrito c : lstCarrito) {
         if (c.getCliente().equals(cliente) &&
             !c.getFecha().isBefore(fechaInicio) && !c.getFecha().isAfter(fechaFin)) {
             total += c.calcularTotal();
         }
     }
     return total;
 }

 // 20) Total en una fecha de un cliente
 public float calcularTotal(LocalDate fecha, Cliente cliente) throws Exception {
     if (cliente == null) throw new Exception("Cliente no válido");

     float total = 0;
     for (Carrito c : lstCarrito) {
         if (c.getCliente().equals(cliente) && c.getFecha().isEqual(fecha)) {
             total += c.calcularTotal();
         }
     }
     return total;
 }

 // 21) Total de un mes/año de un cliente
 public float calcularTotal(int mes, int anio, Cliente cliente) throws Exception {
     if (cliente == null) throw new Exception("Cliente no válido");
     if (mes < 1 || mes > 12) throw new Exception("Mes inválido (" + mes + ")");

     float total = 0;
     for (Carrito c : lstCarrito) {
         if (c.getCliente().equals(cliente) &&
             c.getFecha().getMonthValue() == mes && c.getFecha().getYear() == anio) {
             total += c.calcularTotal();
         }
     }
     return total;
 }

 // 22) Total de un mes/año usando DNI
 public float calcularTotal(int mes, int anio, int dniCliente) throws Exception {
     Cliente cli = traerClientePorDni(dniCliente);
     if (cli == null) throw new Exception("Cliente con DNI " + dniCliente + " no existe");
     return calcularTotal(mes, anio, cli);
 }



	@Override
	public String toString() {
		return "Supermercado [lstProducto=" + lstProducto + ", lstCliente=" + lstCliente + ", lstCarrito=" + lstCarrito
				+ "]";
	}

	public List<Producto> getLstProducto() {
		return lstProducto;
	}

	public void setLstProducto(List<Producto> lstProducto) {
		this.lstProducto = lstProducto;
	}

	public List<Cliente> getLstCliente() {
		return lstCliente;
	}

	public void setLstCliente(List<Cliente> lstCliente) {
		this.lstCliente = lstCliente;
	}

	public List<Carrito> getLstCarrito() {
		return lstCarrito;
	}

	public void setLstCarrito(List<Carrito> lstCarrito) {
		this.lstCarrito = lstCarrito;
	}
	
	

}
