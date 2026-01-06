/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.email;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
/**
 * 发送邮箱服务
 * 
 * @author demo
 */
import org.springframework.stereotype.Service;

@Service
public class Email {

	@Autowired
	private JavaMailSender javaMailSender;
	
	@Autowired
	private SimpleMailMessage simpleMailMessage;

	/**
	 * @方法名: sendMail
	 * @author demo
	 * @throws MessagingException 
	 * @参数名：@param subject 邮件主题
	 * @参数名：@param content 邮件主题内容
	 * @参数名：@param to 收件人Email地址
	 * @描述语: 发送邮件
	 */
	public void sendMail(String subject, String content, String to) throws MessagingException  {

			MimeMessage mimeMessage = javaMailSender.createMimeMessage();
			MimeMessageHelper messageHelper = new MimeMessageHelper(mimeMessage, true);
			messageHelper.setFrom(simpleMailMessage.getFrom()); // 设置发件人Email
			messageHelper.setSubject(subject); // 设置邮件主题
			messageHelper.setText(content); // 设置邮件主题内容
			messageHelper.setTo(to); // 设定收件人Email
			javaMailSender.send(mimeMessage); // 发送附件邮件
	}

	
}
