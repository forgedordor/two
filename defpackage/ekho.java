package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ekho implements Serializable, ekob {
    public static final ekho a;
    private static final long serialVersionUID = 0;
    public final transient ekgb b;
    public final transient ekgb c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        int i = ekgb.d;
        ekgb ekgbVar = ekoe.a;
        a = new ekho(ekgbVar, ekgbVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ekho(ekgb ekgbVar, ekgb ekgbVar2) {
        this.b = ekgbVar;
        this.c = ekgbVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: b()Ljava/util/Map; */
    @Override // defpackage.ekob
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ekgp b() {
        ekgb ekgbVar = this.b;
        if (ekgbVar.isEmpty()) {
            return ekoj.a;
        }
        eknz eknzVar = eknz.a;
        return new ekih(new ekoo(ekgbVar, ekny.a), this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj instanceof ekob) {
            return b().equals(((ekob) obj).b());
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return b().hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return ekmi.g(b());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    Object writeReplace() {
        return new ekhn(b());
    }
}
