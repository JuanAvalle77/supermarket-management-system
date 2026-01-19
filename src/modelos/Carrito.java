package modelos;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;



public class Carrito {
	
	private int idCarrito;
	private LocalDate fecha;
	private LocalTime hora;
	private List<ItemCarrito> lstItem;
	private Cliente cliente;
	
	public Carrito(int idCarrito, LocalDate fecha, LocalTime hora, Cliente cliente) {
	    this.idCarrito = idCarrito;
	    this.fecha = fecha;
	    this.hora = hora;
	    this.cliente = cliente;
	    this.lstItem = new ArrayList<>(); 
	}

	
	public boolean agregarItem(Producto producto, int cantidad) {
	    ItemCarrito itemExistente = traerItem(producto);
	    if (itemExistente != null) {
	        
	        itemExistente.setCantidad(itemExistente.getCantidad() + cantidad);
	        return true;
	    }

	    int id = 0;
	    if (lstItem.size() > 0) {
	        int ultimoIndice = lstItem.size() - 1;
	        ItemCarrito ultimoItem = lstItem.get(ultimoIndice);
	        id = ultimoItem.getIdItem();
	    }

	    ItemCarrito nuevoItem = new ItemCarrito(id + 1, producto, cantidad);
	    return lstItem.add(nuevoItem);
	}
	
	private ItemCarrito traerItem(Producto producto) {
	    for (ItemCarrito item : lstItem) {
	        if (item.getProducto().getIdProducto() == producto.getIdProducto()) {
	            return item;
	        }
	    }
	    return null;
	}
	
	public boolean eliminarItem(Producto producto, int cantidad) throws Exception {
	    ItemCarrito itemExistente = traerItem(producto);
	    if (itemExistente == null) {
	        throw new Exception("Error: El producto " + producto.getProducto() + " no está en el carrito");
	    }

	    if (cantidad >= itemExistente.getCantidad()) {
	        
	        return lstItem.remove(itemExistente);
	    } else {
	        
	        itemExistente.setCantidad(itemExistente.getCantidad() - cantidad);
	        return true;
	    }
	}
	
	public float calcularSubTotal() {
	    float subtotal = 0;
	    for (ItemCarrito item : lstItem) {
	        subtotal += item.getProducto().getPrecio() * item.getCantidad();
	    }
	    return subtotal;
	}
	
	public float calcularTotal() {
	    
	    return calcularSubTotal();
	}




	@Override
	public String toString() {
		return "Carrito [idCarrito=" + idCarrito + ", fecha=" + fecha + ", hora=" + hora + ", lstItem=" + lstItem
				+ ", cliente=" + cliente + "]";
	}

	public int getIdCarrito() {
		return idCarrito;
	}

	public void setIdCarrito(int idCarrito) {
		this.idCarrito = idCarrito;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public LocalTime getHora() {
		return hora;
	}

	public void setHora(LocalTime hora) {
		this.hora = hora;
	}

	public List<ItemCarrito> getLstItem() {
		return lstItem;
	}

	public void setLstItem(List<ItemCarrito> lstItem) {
		this.lstItem = lstItem;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

}
