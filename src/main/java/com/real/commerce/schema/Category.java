package com.real.commerce.schema;


import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Table(name = "categories")
@SQLDelete(sql = "UPDATE categories set deleted_at = CURRENT_TIMESTAMP WHERE ID = ?")
@SQLRestriction("deleted_at IS NULL")
public class Category extends BaseEntity{

    @Column(nullable = false)
    private String name;
    
} 
