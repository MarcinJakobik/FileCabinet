package org.Horus;

import java.util.*;

public class FileCabinet implements Cabinet {
    private List<Folder> folders;

    public FileCabinet(List<Folder> folders) {
        this.folders = folders;
    }

    @Override
    public Optional<Folder> findFolderByName(String name) {
        return findByName(folders, name);
    }

    @Override
    public List<Folder> findFoldersBySize(String size) {
        List<Folder> result = new ArrayList<>();
        return findBySize(folders,result,size);
    }

    @Override
    public int count() {
        return countFolders(folders);
    }

    private Optional<Folder> findByName(List<Folder> folders, String name) {
        for(Folder folder: folders){
            if(name.equals(folder.getName())) {
                return Optional.of(folder);
            }

            if(folder instanceof MultiFolder){
                List<Folder> multiFolder= ((MultiFolder) folder).getFolders();
                    findByName(multiFolder,name);
            }
        }
        return Optional.empty();
    }

    private List<Folder> findBySize(List<Folder> folders, List<Folder> result, String size) {

        for (Folder folder : folders){
            if(size.equals(folder.getSize())){
                result.add(folder);
            }

            if(folder instanceof MultiFolder){
                List<Folder> multiFolder= ((MultiFolder) folder).getFolders();
                findByName(multiFolder,size);
            }
        }
        return result;
    }

    private int countFolders(List<Folder> folders) {
        int count = 0;

        for (Folder folder:folders) {
            count++;

            if(folder instanceof MultiFolder){
                count +=countFolders(((MultiFolder) folder).getFolders());
            }
        }
        return count;
    }
}




