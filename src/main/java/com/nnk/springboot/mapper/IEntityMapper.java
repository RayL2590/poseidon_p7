package com.nnk.springboot.mapper;

public interface IEntityMapper<E, D> {

    /**
     * Convertit une entité en DTO
     * @param entity l'entité à convertir
     * @return le DTO correspondant ou null si l'entité est null
     */
    D toDTO(E entity);

    /**
     * Convertit un DTO en entité
     * @param dto le DTO à convertir
     * @return l'entité correspondante ou null si le DTO est null
     */
    E toEntity(D dto);
}