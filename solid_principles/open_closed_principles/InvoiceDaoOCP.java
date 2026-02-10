package solid_principles.open_closed_principles;

public interface InvoiceDaoOCP {
    public void save();
}

// open for extension, closed for modification
class InvoiceDaoDb implements InvoiceDaoOCP {
    @Override
    public void save() {
        System.out.println("Invoice saved to DB");
    }
}

// open for extension, closed for modification
class InvoiceDaoExcel implements InvoiceDaoOCP {
    @Override
    public void save() {
        System.out.println("Invoice saved to Excel");
    }
}

class Main {
    public static void main(String[] args) {
        InvoiceDaoOCP invoiceDaoDb = new InvoiceDaoDb();
        invoiceDaoDb.save();

        InvoiceDaoOCP invoiceDaoExcel = new InvoiceDaoExcel();
        invoiceDaoExcel.save();
    }
}