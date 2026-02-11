package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.NoSuchElementException;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ekhu extends ekbv implements Serializable {
    public static final ekhu a;
    public static final ekhu b;
    public final transient ekgb c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        int i = ekgb.d;
        a = new ekhu(ekoe.a);
        b = new ekhu(ekgb.r(eknz.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ekhu(ekgb ekgbVar) {
        this.c = ekgbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ekhu a(Iterable iterable) {
        ekhs ekhsVar = new ekhs();
        ekhsVar.c(iterable);
        return ekhsVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: d()Ljava/util/Set; */
    @Override // defpackage.ekoc
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ekhx d() {
        ekgb ekgbVar = this.c;
        if (ekgbVar.isEmpty()) {
            return ekon.a;
        }
        eknz eknzVar = eknz.a;
        return new ekoo(ekgbVar, ekny.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    public final eknz c() {
        ekgb ekgbVar = this.c;
        if (ekgbVar.isEmpty()) {
            throw new NoSuchElementException();
        }
        return new eknz(((eknz) ekgbVar.get(0)).b, ((eknz) ekgbVar.get(ekgbVar.size() - 1)).c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    Object writeReplace() {
        return new ekht(this.c);
    }
}
