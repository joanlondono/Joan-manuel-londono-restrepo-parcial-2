public class ObjPagina {
private String URL;
private String Titulo;
private String FechaAcceso;
public ObjPagina() {
}

public ObjPagina(String uRL, String titulo, String fechaAcceso) {
    URL = uRL;
    Titulo = titulo;
    FechaAcceso = fechaAcceso;
}

public String getURL() {
    return URL;
}
public void setURL(String uRL) {
    URL = uRL;
}
public String getTitulo() {
    return Titulo;
}
public void setTitulo(String titulo) {
    Titulo = titulo;
}
public String getFechaAcceso() {
    return FechaAcceso;
}
public void setFechaAcceso(String fechaAcceso) {
    FechaAcceso = fechaAcceso;
}

    
} 
    

