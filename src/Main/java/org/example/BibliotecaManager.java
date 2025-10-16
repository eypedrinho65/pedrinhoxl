package org.example;


import java.io.File;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;

public class BibliotecaManager { // no usages

    private final String nomeArquivo; // 3 usages

    public BibliotecaManager(String nomeArquivo) { // no usages
        this.nomeArquivo = nomeArquivo;
    }

    public Biblioteca carregar() { // no usages
        File arquivo = new File(nomeArquivo);
        Biblioteca biblioteca;
        if (!arquivo.exists()) {
            System.out.println("Arquivo não encontrado. Criando nova biblioteca.");
            return new Biblioteca();
        }
        try {
            JAXBContext context = JAXBContext.newInstance(Biblioteca.class);
            Unmarshaller unmarshaller = context.createUnmarshaller();

            biblioteca = (Biblioteca) unmarshaller.unmarshal(arquivo);
            return biblioteca;

        } catch (JAXBException e) {
            System.err.println("Erro ao ler o arquivo XML: " + e.getMessage());
            e.printStackTrace();
            return new Biblioteca();
        }
    }

    public void salvar(Biblioteca biblioteca ){ // no usages
        try {
            JAXBContext context = JAXBContext.newInstance(Biblioteca.class);
            Marshaller marshaller = context.createMarshaller();


            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);


            marshaller.marshal(biblioteca, new File(nomeArquivo));

        } catch (JAXBException e) {
            System.err.println("Erro ao salvar o arquivo XML: " + e.getMessage());
            e.printStackTrace();
        }
    }
}





