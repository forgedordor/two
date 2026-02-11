package defpackage;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class escm {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void a(esca escaVar, List list) {
        list.add(escaVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(final ComponentRegistrar componentRegistrar, List list) {
        list.add(new esgu() { // from class: escl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.esgu
            public final Object a() {
                return componentRegistrar;
            }
        });
    }
}
