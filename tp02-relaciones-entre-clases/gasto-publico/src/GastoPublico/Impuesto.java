package GastoPublico;

public class Impuesto {
	double imp1, imp2, imp3, imp4, imp5;
	double gastoMantenimiento;
	
	public Impuesto (double imp1, double imp2, double imp3, double imp4, double imp5, double mantenimiento) {
	this.imp1 = imp1;
	this.imp2 = imp2;
	this.imp3 = imp3;
	this.imp4 = imp4;
	this.imp5 = imp5;
	this.gastoMantenimiento = mantenimiento;
	}
	
	public double getMontoImpuestos(){
		double monto = 0;
		monto += imp1; monto += imp2; monto += imp3; monto += imp4; monto += imp5; monto -= gastoMantenimiento;
		return monto;
	}
}
