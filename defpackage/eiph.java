package defpackage;

import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eiph extends eiol {
    private volatile transient String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eiph(eiqt eiqtVar) {
        super(eiqtVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eipk
    public final String b() {
        if (this.b == null) {
            synchronized (this) {
                if (this.b == null) {
                    this.b = (String) this.a.c().orElseGet(new Supplier() { // from class: eipj
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Supplier
                        public final Object get() {
                            return String.valueOf(((eiol) this).a.d().hashCode());
                        }
                    });
                    if (this.b == null) {
                        throw new NullPointerException("getIdentifier() cannot return null");
                    }
                }
            }
        }
        return this.b;
    }
}
