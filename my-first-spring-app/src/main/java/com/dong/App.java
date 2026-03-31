package com.dong;

import com.dong.base.User;
import com.dong.base.businessexception.BusinessException;
import com.dong.base.service.UserService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.PropertySource;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;


 @Configuration
 @ComponentScan
 @EnableAspectJAutoProxy
 @EnableTransactionManagement
 @PropertySource("jdbc.properties")
public class App 
{
	@Value("${jdbc.url}")
	String jdbcUrl;
	
	@Value("${jdbc.username}")
	String jdbcUsername;
	
	@Value("${jdbc.password}")
	String jdbcPassword;
	
	@Bean
	DataSource createDataSource(){
		HikariConfig config = new HikariConfig();
		config.setJdbcUrl(jdbcUrl);
		config.setUsername(jdbcUsername);
		config.setPassword(jdbcPassword);
		config.addDataSourceProperty("autoCommit", "true");
        config.addDataSourceProperty("connectionTimeout", "5");
        config.addDataSourceProperty("idleTimeout", "60");
        return new HikariDataSource(config);
	}
	
	@Bean
    JdbcTemplate createJdbcTemplate(@Autowired DataSource dataSource) {
        return new JdbcTemplate(dataSource);
    }
	
    public static void main( String[] args )
    {
        ApplicationContext context = new AnnotationConfigApplicationContext(App.class);
		UserService userService = context.getBean(UserService.class);
		User user1,user2;
		try{
			user1 = userService.signup("1991292929@qq.com", "88888888", "kali");
			userService.cancel(user1, "88888888");
		} catch (BusinessException e){
			System.out.println(e);
		}
		try {
			user2 = userService.login("3090123@qq.com", "753159456");
			userService.update(user2, "3090123996@qq.com", "Dawn");
			userService.change_password(user2.getEmail(), "074529", "753159456");
		}catch (BusinessException e){
			System.out.println(e);
		}

	}
}
