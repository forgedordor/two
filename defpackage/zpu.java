package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.data.suggestions.SmartSuggestionData;
import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class zpu implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public zpu(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        zpt zptVar;
        zph zphVar;
        if (fcxyVar instanceof zpt) {
            zptVar = (zpt) fcxyVar;
            int i = zptVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                zptVar.b = i - Integer.MIN_VALUE;
            } else {
                zptVar = new zpt(this, fcxyVar);
            }
        }
        Object obj2 = zptVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = zptVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            ArrayList arrayList = new ArrayList();
            for (aldp aldpVar : (ekgb) obj) {
                aldpVar.getClass();
                if (aldpVar instanceof SmartSuggestionData) {
                    SmartSuggestionData smartSuggestionData = (SmartSuggestionData) aldpVar;
                    MessageIdType messageIdTypeW = smartSuggestionData.w();
                    String strB = aldpVar.b();
                    ezgi ezgiVarM = smartSuggestionData.m();
                    String str = (ezgiVarM.c == 27 ? (ezfn) ezgiVarM.d : ezfn.a).b;
                    str.getClass();
                    zphVar = new zph(messageIdTypeW, strB, str);
                } else {
                    zphVar = null;
                }
                if (zphVar != null) {
                    arrayList.add(zphVar);
                }
            }
            ekgb ekgbVarA = ekfv.a(arrayList);
            zptVar.b = 1;
            if (fdpmVar.fO(ekgbVarA, zptVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
        }
        return fctx.a;
    }
}
