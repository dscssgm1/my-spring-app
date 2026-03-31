package com.dong.base.log;

import org.springframework.stereotype.Component;
import org.springframework.core.annotation.Order;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.JoinPoint;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;


@Aspect
@Component
@Order(2)
public class WriteLog{
	
	private void Stringwritetofile(String context){
		String path = "App.log";
		File file = new File(path);
		File parentDir = file.getParentFile();
		if (parentDir != null && !parentDir.exists()) {
			parentDir.mkdirs();
		}
		try(BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file, true))){
			bufferedWriter.write(context);
			System.out.println(file.getAbsolutePath()+"writed~");
			bufferedWriter.newLine();
		}catch(IOException io){
			System.out.println(io.getMessage());
		}
	}
	
	@Before("@annotation(log)")
	public void Log_Method_Entry(JoinPoint joinPoint, Log log){
		String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
		this.Stringwritetofile(timestamp);
		this.Stringwritetofile("\t运行方法-"+joinPoint.getSignature().getName());
		Object[] args = joinPoint.getArgs();
		if(args != null && args.length > 0){
			StringBuilder args_context = new StringBuilder("\t参数：");
			for(int i = 0;i < args.length; i++){
				args_context.append("\t").append(i + 1).append("-").append(args[i]);
			}
			this.Stringwritetofile(args_context.toString());
		}
	}
	
	@AfterReturning(pointcut="@annotation(Log)",returning = "result")
	public void Log_method_return(JoinPoint joinPoint,Object result){
		this.Stringwritetofile("\t返回-"+result);
	}
	
	@AfterThrowing(pointcut="@annotation(Log)",throwing="exception")
	public void Log_method_exception(JoinPoint joinPoint,Exception exception){
		this.Stringwritetofile("\t异常-"+exception);
	}
}