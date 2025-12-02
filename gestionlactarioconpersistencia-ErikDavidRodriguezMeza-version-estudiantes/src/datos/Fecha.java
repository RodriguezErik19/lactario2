package datos;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Fecha {
	private Integer dia; //se cambia de int a Integer para poder asignar null
	private Integer mes; //se cambia de int a Integer para poder asignar null
	private Integer anio; //se cambia de int a Integer para poder asignar null
	public Fecha(String s) {
		//buscamos la primera ocurrencia
		int pos1 = s.indexOf('/');
		//buscamos la ultima ocurrencia
		int pos2 = s.lastIndexOf('/');
		//Procesamos el dia
		String sDia = s.substring(0,pos1);
		dia = Integer.parseInt(sDia);
		//Procesamos el mes
		String sMes = s.substring(pos1+1,pos2);
		mes = Integer.parseInt(sMes);
		//Procesamos el anio
		String sAnio=s.substring(pos2+1);
		anio = Integer.parseInt(sAnio);
	}
	public Fecha() {
		this.dia = null;//1;
		this.mes = null;//1;
		this.anio = null;//2000;
		
	}
	public Fecha(int dia, int mes, int anio) {
		this.dia = dia;
		this.mes = mes;
		this.anio = anio;
	}
	public int getDia() {
		return dia;
	}
	public void setDia(int dia) {
		this.dia = dia;
	}
	public int getMes() {
		return mes;
	}
	public void setMes(int mes) {
		this.mes = mes;
	}
	public int getAnio() {
		return anio;
	}
	public void setAnio(int anio) {
		this.anio = anio;
	}
	public Fecha obtenerFechaSistema() {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate fechaActual = LocalDate.now();
        String fechaFormateada = fechaActual.format(formatter);
		return new Fecha(fechaFormateada);
		
    }
	/**
	 * Calcula la edad en meses entre la fecha actual (this) y la fecha de nacimiento recibida.
	 * Debes considerar años, meses y días para obtener el total de meses completos.
	 * Ejemplo: Si la diferencia es 1 año y 3 meses, debe devolver 15 meses.
	 * @param fechaNacimiento Fecha de nacimiento
	 * @return Edad en meses
	 */
	public int calcularEdadMeses(Fecha fechaNacimiento) {
		if (fechaNacimiento == null) {
			throw new IllegalArgumentException("fechaNacimiento no puede ser null");
		}
		LocalDate nacimiento = fechaNacimiento.toLocalDate();
		LocalDate actual = this.toLocalDate();
		if (nacimiento.isAfter(actual)) {
			return 0;
		}
		Period periodo = Period.between(nacimiento, actual);
		int mesesCompletos = periodo.getYears() * 12 + periodo.getMonths();
		return mesesCompletos;
	}
	/**
	 * Calcula la edad en días entre la fecha actual (this) y la fecha de nacimiento recibida.
	 * Debes considerar años, meses y días para obtener el total de días completos.
	 * Ejemplo: Si la diferencia es 1 año, 2 meses y 5 días, debe devolver el total de días.
	 * @param fechaNacimiento Fecha de nacimiento
	 * @return Edad en días
	 */
	public int calcularEdadDias(Fecha fechaNacimiento) {
		if (fechaNacimiento == null) {
			throw new IllegalArgumentException("fechaNacimiento no puede ser null");
		}
		LocalDate nacimiento = fechaNacimiento.toLocalDate();
		LocalDate actual = this.toLocalDate();
		long dias = ChronoUnit.DAYS.between(nacimiento, actual);
		if (dias < 0) {
			return 0;
		}
		return (int) dias;
	}
		/**
		 * Calcula la edad en años entre la fecha actual (this) y la fecha de nacimiento recibida.
		 * Debes considerar si el cumpleaños ya pasó este año para ajustar el resultado.
		 * Ejemplo: Si nació en 2000 y estamos en 2025 pero aún no cumple años, debe devolver 24.
		 * @param fechaNacimiento Fecha de nacimiento
		 * @return Edad en años
		 */
		public int calcularEdadAnios(Fecha fechaNacimiento) {
			if (fechaNacimiento == null) {
				throw new IllegalArgumentException("fechaNacimiento no puede ser null");
			}
			LocalDate nacimiento = fechaNacimiento.toLocalDate();
			LocalDate actual = this.toLocalDate();
			if (nacimiento.isAfter(actual)) {
				return 0;
			}
			Period periodo = Period.between(nacimiento, actual);
			return periodo.getYears();
		}

		// aulixiarr para convertir esta instancia a LocalDate 
		private LocalDate toLocalDate() {
			if (this.dia == null || this.mes == null || this.anio == null) {
				throw new IllegalStateException("Fecha incompleta: dia/mes/año requeridos");// manda una 
				// excepcion si la fecha esta incommpleta
			}
			return LocalDate.of(this.anio, this.mes, this.dia);
		}
	
	
	@Override
	public String toString() {
	//retorna dia mes y año
		return dia+"/"+mes+"/"+anio;
	}
}
