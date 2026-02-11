package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dzyt implements eyif {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dzyn a(Context context, final eygg eyggVar, final fcsu fcsuVar, final fcsu fcsuVar2, final fcsu fcsuVar3) {
        Context context2 = dzyn.a;
        final dzym dzymVar = new dzym();
        dzymVar.a = context;
        eyggVar.getClass();
        dzymVar.b = new ejxr() { // from class: dzyq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return (eosd) eyggVar.b();
            }
        };
        final ejxr ejxrVar = new ejxr() { // from class: dzyr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return (ejwi) fcsuVar.b();
            }
        };
        dzymVar.c = new ejxr() { // from class: dzyl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                dzym dzymVar2 = dzymVar;
                return (eaaa) ((ejwi) ejxrVar.get()).d(dzyn.d(dzymVar2.a));
            }
        };
        dzymVar.d = new ejxr() { // from class: dzyr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return (ejwi) fcsuVar2.b();
            }
        };
        dzymVar.e = new ejxr() { // from class: dzys
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return (ecev) fcsuVar3.b();
            }
        };
        return dzymVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcsu
    public final /* bridge */ /* synthetic */ Object b() {
        throw null;
    }
}
