public class FileSystemCat {
    public static void main(String[] args) throws Exception {
        String localPath = args[0];
        String dfsPath = args[1];
        InputStream in = null;
        OutputStream out = null;
        Configuration conf = new Configuration();  // (1)
        FileSystem fs = FileSystem.get(URI.create(dfsPath), conf);  // (2)
        try {
            in = new BufferedInputStream(new FileInputStream(localPath));  // (3)
            out = fs.create(new Path(dfsPath), new Progressable() {
                @Override
                public void progress() {
                    // 反馈写入进度
                    System.out.print(" . ");
                }
            });
            IOUtils.copy(in, out);  // (4)
        } catch (Exception e) {
            e.printStackTrace();
            IOUtils.closeStream(in);
            IOUtils.closeStream(out);
        }
    }
}