package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* compiled from: PG */
/* loaded from: classes5.dex */
public class ejzn<K, V> implements Serializable, ejye {
    private static final long serialVersionUID = 1;
    public final ekak a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ejzn(ekak ekakVar) {
        this.a = ekakVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use ManualSerializationProxy");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejye
    public final Object b(Object obj) {
        obj.getClass();
        ekak ekakVar = this.a;
        int iA = ekakVar.a(obj);
        return ekakVar.b(iA).f(obj, iA);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejye
    public final void c(Object obj) {
        this.a.remove(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejye
    public final void d(Object obj, Object obj2) {
        this.a.put(obj, obj2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    Object writeReplace() {
        return new ejzo(this.a);
    }
}
