package be.bstorm.models;

public interface IBaseEntity<T> {

    T getId();
    void setId(T id);
}
