// Question 17: Create interfaces Printer and Scanner, and MultiFunctionMachine implementing both with encapsulated machineName and machineId.

interface Printer { void print(); }
interface ScannerDevice { void scan(); }

class MultiFunctionMachine implements Printer, ScannerDevice {
    private String machineName;
    private int machineId;

    public void setMachineName(String name) { this.machineName = name; }
    public String getMachineName() { return machineName; }
    public void setMachineId(int id) { this.machineId = id; }
    public int getMachineId() { return machineId; }

    public void print() { System.out.println(getMachineName() + " (#" + getMachineId() + ") is printing..."); }
    public void scan() { System.out.println(getMachineName() + " (#" + getMachineId() + ") is scanning..."); }
}

public class Q17_MultiFunctionMachine {
    public static void main(String[] args) {
        MultiFunctionMachine mfm = new MultiFunctionMachine();
        mfm.setMachineName("HP LaserJet Pro");
        mfm.setMachineId(402);
        mfm.print();
        mfm.scan();
    }
}
