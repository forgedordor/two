package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public class rbw implements Cloneable {
    public rul a = rui.b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: clone()Ljava/lang/Object; */
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final rbw clone() {
        try {
            return (rbw) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean equals(Object obj) {
        if (obj instanceof rbw) {
            return rvk.l(this.a, ((rbw) obj).a);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        rul rulVar = this.a;
        if (rulVar != null) {
            return rulVar.hashCode();
        }
        return 0;
    }
}
