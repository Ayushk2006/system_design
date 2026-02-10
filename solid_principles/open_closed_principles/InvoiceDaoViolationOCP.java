package solid_principles.open_closed_principles;

public class InvoiceDaoViolationOCP {
    private String name;

    public InvoiceDaoViolationOCP(String name) {
        this.name = name;
    }

    public void saveInvoiceToDB() {
        System.out.println("Invoice saved to DB for " + name);
    }

    /**
     * It is vioaltion of open closed principle. for adding new feature always use
     * inheritance instead of modifying existing class.
     * New feature is to save invoice to excel.
     * so we need to create new class for this feature and it should implement same
     * interface.
     */
    public void saveInvoiceToExcel() {
        System.out.println("Invoice saved to Excel for " + name);
    }

}
