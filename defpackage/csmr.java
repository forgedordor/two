package defpackage;

import android.content.Context;
import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csmr implements eyif {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static lkb a(final Context context, fdjx fdjxVar) throws IOException {
        context.getClass();
        fdjxVar.getClass();
        eieu eieuVarH = eiiy.h("SpatulaAccountDataModule.provideSpatulaAccountDataStore");
        try {
            csmn csmnVar = (csmn) csmo.a.createBuilder();
            csmnVar.getClass();
            lkb lkbVarA = lkc.a(new lmj(csmp.a(csmnVar)), null, fcvo.a, fdjxVar, new fdae() { // from class: csmq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    return ljo.a(context, "spatula.pb");
                }
            });
            fczl.a(eieuVarH, null);
            return lkbVarA;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcsu
    public final /* bridge */ /* synthetic */ Object b() {
        throw null;
    }
}
