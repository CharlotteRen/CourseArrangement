package com.itheima.springstart.schedule.model;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "department")
public class Department {

    @Id
    @NotBlank(message = "部门代码不能为空")
    @Size(max = 20, message = "部门代码长度不能超过20个字符")
    @Column(name = "id", length = 20, nullable = false)
    private String id;

    @Size(max = 20, message = "部门名称长度不能超过20个字符")
    @Column(name = "name", length = 20)
    private String name;

    // 原本使用正则强校验 Y/N/是/否，这里完全放开，由业务层自行控制
    @Column(name = "eno", length = 1)
    private String eno;

    @Column(name = "date")
    @Temporal(TemporalType.DATE)
    private Date date;

    @Size(max = 20, message = "所属单位类别长度不能超过20个字符")
    @Column(name = "type_class", length = 20)
    private String typeClass;

    @Size(max = 20, message = "所属单位办别长度不能超过20个字符")
    @Column(name = "type_depart", length = 20)
    private String typeDepart;

    @Size(max = 20, message = "上级部门长度不能超过20个字符")
    @Column(name = "super_depart", length = 20)
    private String superDepart;

    @Column(name = "course", length = 1)
    private String course;

    @Column(name = "class", length = 1)
    private String classDept;

    // 注意：列名避免使用 MySQL 关键字，使用 use_flag 替代 use
    @Column(name = "use_flag", length = 1, columnDefinition = "char(1)")
    private String use;

    @Column(name = "depart", length = 1)
    private String depart;
}
