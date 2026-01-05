package com.example.backend.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import com.example.backend.domain.dto.Country;
import com.example.backend.form.dto.Pageable;

@Mapper
public interface CountryMapper {
	
	@Select("""
			select 
				country_id as countryId, 
				country, 
				last_update as lastUpdate 
			from
				country
			where country_id = #{key}
			""")
	Country selectOne(int key);
	
	@Select("""
			select 
				country_id as countryId, 
				country 
			from
				country
			order by country_id desc
			limit #{beginRow}, #{rowPerPage} 
			""")
	List<Country> selectAll(Pageable page);
	
	@Insert("""
			insert into country
				(country)
			values
				(#{country})
			""")
	int insert(Country c);
	
	@Update("""
			update 
				country
			set
				country = #{country}
			where country_id = #{countryId}
			""")
	int update(Country c);
	
	@Delete("""
			delete from country where country_id = #{key}
			""")
	int delete(int key);
}
