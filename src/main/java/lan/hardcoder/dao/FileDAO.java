package lan.hardcoder.dao;

import lan.hardcoder.Model.File;
import lan.hardcoder.Model.FileSystem;
import org.hibernate.Session;

import java.util.List;

public class FileDAO {
    private Session session;

    public FileDAO(Session session) {
        this.session = session;
    }

    public List<File>  getFileList(FileSystem fileSystemId) {
        return this.session.createQuery("from File where fileSystem =:fsId and deletedAt is null ",File.class).setParameter("fsId", fileSystemId).getResultList();
    }

}
