package com.mohan.mysql_stored_procedure_practice.mapper;

public interface IMapper<A,B>{

    A mapFrom(B b);

    B mapTo(A a);
}
