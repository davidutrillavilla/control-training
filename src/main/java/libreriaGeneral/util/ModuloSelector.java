package libreriaGeneral.util;

public enum ModuloSelector {

    INSTANCE;

    private ModuloSelector() {}

    public void set(String modulo) {

        libreriaGeneral.util.FlashRequest.setAttributeOfSession("MODULO", modulo);
    }

    public String getModulo() {

        return (String) libreriaGeneral.util.FlashRequest.getAttributeOfSession(String.class, "MODULO");

    }

    public void uset() {

        FlashRequest.setAttributeOfSession("MODULO", (Object) null);

    }
}
