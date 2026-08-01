package lecture16;
import tester.Tester;

interface IFunc<T, R> {
    R apply(T t);
}
interface IList<T> {
    <U> IList<U> map(IFunc<T, U> f);;
}

class MtList<T> implements IList<T> {
    public <U> IList<U> map(IFunc<T, U> f) {
        return new MtList<U>();
    }
}

class ConsList<T> implements IList<T> {
    T first;
    IList<T> rest;
    ConsList(T first, IList<T> rest) {
        this.first = first;
        this.rest = rest;
    }
    public <U> IList<U> map(IFunc<T, U> f) {
        return new ConsList<U>(f.apply(this.first), this.rest.map(f));
    }
}
