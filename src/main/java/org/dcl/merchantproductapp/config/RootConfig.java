package org.dcl.merchantproductapp.config;

import java.util.Properties;
import javax.sql.DataSource;
import org.apache.commons.dbcp2.BasicDataSource;
import org.hibernate.SessionFactory;
import org.springframework.context.annotation.*;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@ComponentScan(basePackages = { "org.dcl.merchantproductapp.repository", "org.dcl.merchantproductapp.service" })
@EnableTransactionManagement
public class RootConfig {
	@Bean
	public DataSource dataSource() {
		BasicDataSource ds = new BasicDataSource();
		ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
		ds.setUrl(
				"jdbc:mysql://localhost:3306/spring-mvc-merchantproductappdb?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC");
		ds.setUsername("root");
		ds.setPassword("admin");
		ds.setInitialSize(2);
		ds.setMaxTotal(10);
		return ds;
	}

	@Bean
	public LocalSessionFactoryBean sessionFactory(DataSource dataSource) {
		LocalSessionFactoryBean f = new LocalSessionFactoryBean();
		f.setDataSource(dataSource);
		f.setPackagesToScan("org.dcl.merchantproductapp.dto");
		Properties p = new Properties();
		p.setProperty("hibernate.dialect", "org.hibernate.dialect.MySQL8Dialect");
		p.setProperty("hibernate.hbm2ddl.auto", "update");
		p.setProperty("hibernate.show_sql", "true");
		p.setProperty("hibernate.format_sql", "true");
		f.setHibernateProperties(p);
		return f;
	}

	@Bean
	public HibernateTransactionManager transactionManager(SessionFactory sf) {
		return new HibernateTransactionManager(sf);
	}
}
