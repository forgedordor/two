package defpackage;

import android.content.Context;
import android.net.Uri;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.multishare.chip.ChipData;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class afuq implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ Context b;
    final /* synthetic */ fcsu c;
    final /* synthetic */ afmz d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afuq(fdpm fdpmVar, Context context, fcsu fcsuVar, afmz afmzVar) {
        this.a = fdpmVar;
        this.b = context;
        this.c = fcsuVar;
        this.d = afmzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        afup afupVar;
        char c;
        dkpi dkpfVar;
        if (fcxyVar instanceof afup) {
            afupVar = (afup) fcxyVar;
            int i = afupVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                afupVar.b = i - Integer.MIN_VALUE;
            } else {
                afupVar = new afup(this, fcxyVar);
            }
        }
        Object obj2 = afupVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = afupVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            List<ChipData> listC = ((afmy) obj).c();
            ArrayList arrayList = new ArrayList(fcva.p(listC, 10));
            for (ChipData chipData : listC) {
                Context context = this.b;
                chipData.getClass();
                Uri uri = chipData.d;
                boolean z = chipData.e;
                if (uri != null) {
                    dkpfVar = new dkpf(uri, Boolean.valueOf(z), null, 0, null, 28);
                } else {
                    String str = chipData.c;
                    if (str != null) {
                        String str2 = chipData.b;
                        if (str2.length() == 0) {
                            dkpfVar = new dkph(new udt(str), 1, 1);
                        } else {
                            c = 0;
                            dkpfVar = new dkpe(new udu(str), str2.charAt(0));
                        }
                    } else {
                        c = 0;
                        Uri uriM = cpbr.m(context);
                        uriM.getClass();
                        dkpfVar = new dkpf(uriM, Boolean.valueOf(z), null, 0, null, 28);
                    }
                    dkrk dkrkVar = new dkrk(dkpfVar, null, 0, 0, 0.0f, null, 62);
                    String str3 = chipData.b;
                    Object[] objArr = new Object[1];
                    objArr[c] = str3;
                    String string = context.getString(R.string.selected_recipient_remove_action, objArr);
                    string.getClass();
                    arrayList.add(new djqp(dkrkVar, str3, null, new dihd(string, new afuo(this.c, this.d, chipData)), 4));
                }
                c = 0;
                dkrk dkrkVar2 = new dkrk(dkpfVar, null, 0, 0, 0.0f, null, 62);
                String str32 = chipData.b;
                Object[] objArr2 = new Object[1];
                objArr2[c] = str32;
                String string2 = context.getString(R.string.selected_recipient_remove_action, objArr2);
                string2.getClass();
                arrayList.add(new djqp(dkrkVar2, str32, null, new dihd(string2, new afuo(this.c, this.d, chipData)), 4));
            }
            afupVar.b = 1;
            if (fdpmVar.fO(arrayList, afupVar) == fcylVar) {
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
