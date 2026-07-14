package com.example.filefoldermanagement.service;

import org.springframework.stereotype.Service;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class VirtualFileService {

    private final File kokQovluq;

    public VirtualFileService() {
        this.kokQovluq = new File("storage");
        if (!kokQovluq.exists()) {
            kokQovluq.mkdirs();
        }
    }

    public File resolve(String verilenYol) throws IOException {
        File hedef = new File(kokQovluq, verilenYol);

        String kokYol = kokQovluq.getCanonicalPath();
        String hedefYol = hedef.getCanonicalPath();

        if (!hedefYol.startsWith(kokYol)) {
            throw new SecurityException("Yol icazeli saheden kenardadir: " + verilenYol);
        }
        return hedef;
    }

// Qovluq yaratmaq

    public boolean createFolder(String yol) throws IOException {
        File qovluq = resolve(yol);
        boolean netice = qovluq.mkdirs();
        return netice;
    }

//Fayl yaratmaq
    public boolean createFile(String yol, String content) throws IOException {
        File fayl = resolve(yol);
        fayl.getParentFile().mkdirs();
        boolean yarandi = fayl.createNewFile();
        FileWriter faylYazici = new FileWriter(fayl);
        BufferedWriter yazici = new BufferedWriter(faylYazici);
        yazici.write(content);
        yazici.close();
        return yarandi;
    }

// Fayl/Qovluq silmek

    public boolean delete(String yol) throws IOException {
        File hedef = resolve(yol);
        return tamSil(hedef);
    }

    public boolean tamSil(File fayl) {
        if (fayl.isDirectory()) {
            File[] children = fayl.listFiles();
            if (children != null) {
                for (File child : children) {
                    tamSil(child);
                }
            }
        }
        return fayl.delete();
    }
//Strukturu vermek

    public String tree() {
        StringBuilder netice = new StringBuilder();
        netice.append(kokQovluq.getName()).append("\n");
        treeYaz(kokQovluq, "", netice);
        return netice.toString();
    }

    public void treeYaz(File qovluq, String indent, StringBuilder netice) {
        File[] elements = qovluq.listFiles();
        if (elements == null) return;
        for (File element : elements) {
            netice.append(indent).append(element.getName()).append("\n");
            if (element.isDirectory()) {
                treeYaz(element, indent + "     ", netice);
            }
        }
    }
//Ada gore axtarmaq
    public List<String> search(String name) {
        List<String> netice = new ArrayList<>();
        axtar(kokQovluq, name, netice);
        return netice;
    }

    public void axtar(File qovluq, String name, List<String> netice) {
        File[] elements = qovluq.listFiles();
        if (elements == null) return;
        for (File element : elements) {
            if (element.getName().contains(name)) {
                netice.add(element.getPath());
            }
            if (element.isDirectory()) {
                axtar(element, name, netice);
            }
        }

    }
//Fayli oxumaq
    public String read(String yol) throws IOException {
        File fayl = resolve(yol);
        StringBuilder netice = new StringBuilder();
        BufferedReader oxuyucu = new BufferedReader(new FileReader(fayl));
        String setir;
        while ((setir = oxuyucu.readLine()) != null) {
            netice.append(setir).append("\n");
        }
        oxuyucu.close();
        return netice.toString();
    }

// Fayli kopylamaq
    public boolean copy(String menbeYol, String hedefYol) throws IOException {
        File menbe = resolve(menbeYol);
        File hedef = resolve(hedefYol);
        hedef.getParentFile().mkdirs();

        FileInputStream giris = new FileInputStream(menbe);
        FileOutputStream cixis = new FileOutputStream(hedef);
        byte[] bufer = new byte[1024];
        int oxunan;
        while ((oxunan = giris.read(bufer)) != -1) {
            cixis.write(bufer, 0, oxunan);
        }
        giris.close();
        cixis.close();
        return true;
    }
//Adini deyismek
    public boolean rename(String menbeYol, String hedefYol) throws IOException {
        File menbe = resolve(menbeYol);
        File hedef = resolve(hedefYol);
        hedef.getParentFile().mkdirs();
        return menbe.renameTo(hedef);
    }

// Fayl haqqinda info
    public Map<String, Object> info(String yol) throws IOException {
        File fayl = resolve(yol);
        BasicFileAttributes atributlar =
                Files.readAttributes(fayl.toPath(), BasicFileAttributes.class);

        Map<String, Object> netice = new HashMap<>();
        netice.put("ad", fayl.getName());
        netice.put("olcu", fayl.length());
        netice.put("yaradilmaTarixi", atributlar.creationTime().toString());
        return netice;
    }


}
