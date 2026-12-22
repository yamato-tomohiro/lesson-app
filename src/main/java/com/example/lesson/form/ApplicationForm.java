package com.example.lesson.form;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class ApplicationForm {
	private Integer slotId;

	@NotBlank(message = "お名前を入力してください")
	@Size(max = 20, message = "お名前は20文字までです")
	private String name;

	@NotBlank(message = "メールアドレスを入力してください")
	@Email(message = "メールアドレスの形式が正しくありません(@を含めてください)")
	@Size(max = 100, message = "メールアドレスは100文字までです")
	private String email;

	@Pattern(regexp = "^[0-9-]*$", message = "電話番号は数字とハイフンで入力してください")
	@Size(max = 15, message = "電話番号は15文字までです")
	private String phone;

	@Size(max = 200, message = "備考は200文字までです")
	private String note;

	
	public Integer getSlotId() {
		return slotId;
	}

	public void setSlotId(Integer slotId) {
		this.slotId = slotId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}
}

