package com.digitalsystemfroup.tipti.repos;

import com.digitalsystemfroup.tipti.domain.Empresa;
import com.digitalsystemfroup.tipti.domain.Item;
import com.digitalsystemfroup.tipti.domain.Producto;

import java.util.List;
import java.util.Optional;


import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


public interface ItemRepository extends JpaRepository<Item, Long> {
	
	List<Item> findByIdproducto(Producto producto);
	
	@Query( value =  "SELECT i,s,d from Saldobodegaitem s "
			+ "inner join s.iditem i on s.iditem=i.iditem and (i.nombre like %:texto% or i.descripcion like %:texto%) "
			+ "inner join i.idproducto p on i.idproducto=p.idproducto "
			+ "inner join p.idcategoria c on c.idcategoria=p.idcategoria and c.idcategoria=:idCateg "
			+ "inner join Detalleprecio d on d.iditem=i.iditem",
			countQuery = "SELECT count(*) from Saldobodegaitem s "
					+ "inner join s.iditem i on s.iditem=i.iditem and (i.nombre like %:texto% or i.descripcion like %:texto%) "
					+ "inner join i.idproducto p on i.idproducto=p.idproducto "
					+ "inner join p.idcategoria c on c.idcategoria=p.idcategoria and c.idcategoria=:idCateg "
					+ "inner join Detalleprecio d on d.iditem=i.iditem")
	Page<Object[]> ItemsCategoria(@Param("idCateg") long idCateg,@Param("texto") String Texto,org.springframework.data.domain.Pageable pageable);
	
	@Query(value =  "SELECT i,s,d from Saldobodegaitem s "
			+ "inner join s.iditem i on s.iditem=i.iditem and (i.nombre like %:texto% or i.descripcion like %:texto%) "
			+ "inner join i.idproducto p on i.idproducto=p.idproducto and p.idsubcategoria = :idSubcate "
			+ "inner join p.idcategoria c on c.idcategoria=p.idcategoria and c.idcategoria=:idCateg "
			+ "inner join Detalleprecio d on d.iditem=i.iditem ",
			countQuery = "SELECT count(*) from Saldobodegaitem s "
					+ "inner join s.iditem i on s.iditem=i.iditem and (i.nombre like %:texto% or i.descripcion like %:texto%) "
					+ "inner join i.idproducto p on i.idproducto=p.idproducto and p.idsubcategoria = :idSubcate "
					+ "inner join p.idcategoria c on c.idcategoria=p.idcategoria and c.idcategoria=:idCateg "
					+ "inner join Detalleprecio d on d.iditem=i.iditem ")
	Page<Object[]> ItemsCategoriaSubcatego(@Param("idCateg") long idCateg,@Param("idSubcate") long idSubcate,@Param("texto") String Texto,org.springframework.data.domain.Pageable pageable);
	
	
	@Query(value =  "SELECT i,s,d from Saldobodegaitem s "
			+ "inner join s.iditem i on s.iditem=i.iditem and (i.nombre like %:texto% or i.descripcion like %:texto%) "
			+ "inner join i.idproducto p on i.idproducto=p.idproducto and p.idsubcategoria = :idSubcate "
			+ "inner join p.idcategoria c on c.idcategoria=p.idcategoria "
			+ "inner join Detalleprecio d on d.iditem=i.iditem",
			countQuery = "SELECT count(*) from Saldobodegaitem s "
					+ "inner join s.iditem i on s.iditem=i.iditem and (i.nombre like %:texto% or i.descripcion like %:texto%) "
					+ "inner join i.idproducto p on i.idproducto=p.idproducto and p.idsubcategoria = :idSubcate "
					+ "inner join p.idcategoria c on c.idcategoria=p.idcategoria "
					+ "inner join Detalleprecio d on d.iditem=i.iditem")
	Page<Object[]> ItemsSubcatego(@Param("idSubcate") long idSubcate,@Param("texto") String Texto,org.springframework.data.domain.Pageable pageable);

	@Query(value =  "SELECT i,s,d from Saldobodegaitem s "
			+ "inner join s.iditem i on s.iditem=i.iditem "
			+ "inner join i.idproducto p on i.idproducto=p.idproducto "
			+ "inner join p.idcategoria c on c.idcategoria=p.idcategoria "
			+ "inner join Detalleprecio d on d.iditem=i.iditem",
			countQuery = "SELECT count(*) from Saldobodegaitem s "
					+ "inner join s.iditem i on s.iditem=i.iditem "
					+ "inner join i.idproducto p on i.idproducto=p.idproducto "
					+ "inner join p.idcategoria c on c.idcategoria=p.idcategoria "
					+ "inner join Detalleprecio d on d.iditem=i.iditem")
	Page<Object[]> ItemsTodo(@Param("idSubcate") long idSubcate,org.springframework.data.domain.Pageable pageable);
	
	@Query( value =  "SELECT i,s,d from Saldobodegaitem s "
			+ "inner join s.iditem i on s.iditem=i.iditem "
			+ "inner join i.idproducto p on i.idproducto=p.idproducto "
			+ "inner join p.idcategoria c on c.idcategoria=p.idcategoria "
			+ "inner join Detalleprecio d on d.iditem=i.iditem",
			countQuery = "SELECT count(*) from Saldobodegaitem s "
			+ "inner join s.iditem i on s.iditem=i.iditem "
			+ "inner join i.idproducto p on i.idproducto=p.idproducto "
			+ "inner join p.idcategoria c on c.idcategoria=p.idcategoria "
			+ "inner join Detalleprecio d on d.iditem=i.iditem")
	Page<Object[]> ItemsTodoPage(@Param("idSubcate") long idSubcate, org.springframework.data.domain.Pageable pageable);
	
}
