package com.example.demo.controller;

import java.util.List;
import java.util.Map;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.User;

@RestController
public class SampleController {

	@Autowired
	JdbcTemplate jdbctemplate;
	
	@GetMapping("/vue")
	public ResponseEntity<User> hellovue(@RequestParam(required = false) String user, Model model) {

		User returnUser = new User();

		if (Objects.nonNull(user)) {
			// SQL組み立て
			String sql = "select id, name, age from ndb.m_user where name = ?";
	
			// SQL発行
			List<Map<String, Object>> shain = jdbctemplate.queryForList(sql, user);
	
			// 結果が取得できた場合は上書きする。
			// このサンプルでは複数件結果が返ることは想定しない
			if (shain.size() > 0) {
				returnUser.setResult("検索に成功しました");
				returnUser.setId(shain.get(0).get("id").toString());
				returnUser.setUsername(shain.get(0).get("name").toString());
				returnUser.setAge(shain.get(0).get("age").toString());
			} else {
				returnUser.setResult("対象が存在しません");
			}
		}
		return new ResponseEntity<User>(returnUser, HttpStatus.OK);
	}

	@GetMapping("/hello")
	public String hello(@RequestParam(required = false) String name, Model model) {

		if (name == null) {
			name = "入力ページ";
		}
		model.addAttribute("name", name);
		return "hello";
	}

	@GetMapping("/NextPage")
	public String NextPage(@RequestParam(required = false) String name,
			@RequestParam(required = false) String username,Model model) {

		if (name == null) {
			name = "確認ページ";
		}
		model.addAttribute("name", name);
	
		// SQL組み立て
		String sql = "select id, name, age from ndb.m_user where name = ?";

		// SQL発行
		List<Map<String, Object>> shain = jdbctemplate.queryForList(sql, username);

		String result = "対象が存在しません";
		model.addAttribute("result", result);

		// 結果が取得できた場合は上書きする。
		// このサンプルでは複数件結果が返ることは想定しない
		if (shain.size() > 0) {
			model.addAttribute("result", "検索に成功しました");
			model.addAttribute("id", shain.get(0).get("id").toString());
			model.addAttribute("username", shain.get(0).get("name").toString());
			model.addAttribute("age", shain.get(0).get("age").toString());
		}
		return "NextPage";
	}




}