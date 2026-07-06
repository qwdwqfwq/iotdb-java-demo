import org.apache.iotdb.session.Session;
import org.apache.iotdb.rpc.IoTDBConnectionException;
import org.apache.iotdb.rpc.StatementExecutionException;

public class IoTDBConnectDemo {
    public static void main(String[] args) {
        // 1. 创建Session对象（还没真正连接）
        // 参数：IP地址、端口号、用户名、密码
        Session session = new Session("127.0.0.1", 6667, "root", "root");
        
        try {
            // 2. 打开连接（真正连上去）
            session.open();
            System.out.println("✅ IoTDB连接成功！");
            
            // 3. 这里做各种数据库操作...
            
        } catch (IoTDBConnectionException e) {
            // 连接失败
            System.out.println("❌ 连接IoTDB失败！");
            System.out.println("请检查：1. 服务是否启动  2. IP端口是否正确  3. 用户名密码是否对");
            e.printStackTrace();
        } finally {
            // 4. 用完关闭连接
            if (session != null) {
                try {
                    session.close();
                    System.out.println("🔌 连接已关闭");
                } catch (IoTDBConnectionException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}