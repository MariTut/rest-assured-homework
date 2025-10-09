package SOAP.CONFIG;

import SOAP.db.mapper.EmployeeMapper;
import org.apache.ibatis.datasource.pooled.PooledDataSource;
import org.apache.ibatis.mapping.Environment;
import org.apache.ibatis.session.Configuration;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.apache.ibatis.transaction.TransactionFactory;
import org.apache.ibatis.transaction.jdbc.JdbcTransactionFactory;

import javax.sql.DataSource;

public class DataBaseConfig {

    private static final String DRIVER = "org.h2.Driver";
    private static final String URL = "jdbc:h2:tcp://localhost:9093/./companyDB;DB_CLOSE_DELAY=-1;AUTO_SERVER=TRUE;MODE=MSSQLServer;DATABASE_TO_UPPER=FALSE;CASE_INSENSITIVE_IDENTIFIERS=TRUE";
    private static final String ENVIRONMENT_ID = "development";

    public static EmployeeMapper dbMapper() {
        DataSource dataSource = createDataSource();
        SqlSessionFactory sqlSessionFactory = createSqlSessionFactory(dataSource);
        SqlSession sqlSession = openSqlSession(sqlSessionFactory);
        return sqlSession.getMapper(EmployeeMapper.class);
    }

    private static DataSource createDataSource() {
        PooledDataSource dataSource = new PooledDataSource();
        dataSource.setDriver(DRIVER);
        dataSource.setUrl(URL);
        return dataSource;
    }

    private static SqlSessionFactory createSqlSessionFactory(DataSource dataSource) {
        TransactionFactory transactionFactory = new JdbcTransactionFactory();
        Environment environment = new Environment(ENVIRONMENT_ID, transactionFactory, dataSource);
        Configuration configuration = new Configuration(environment);
        configuration.addMapper(EmployeeMapper.class);
        return new SqlSessionFactoryBuilder().build(configuration);
    }

    private static SqlSession openSqlSession(SqlSessionFactory sqlSessionFactory) {
        return sqlSessionFactory.openSession(true);
    }
}