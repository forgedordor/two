package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class anxf {
    private final fcsu a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public anxf(fcsu fcsuVar) {
        fcsuVar.getClass();
        this.a = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ekgb ekgbVar, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        anxe anxeVar;
        if (fcxyVar instanceof anxe) {
            anxeVar = (anxe) fcxyVar;
            int i = anxeVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                anxeVar.c = i - Integer.MIN_VALUE;
            } else {
                anxeVar = new anxe(this, fcxyVar);
            }
        }
        Object objC = anxeVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = anxeVar.c;
        boolean z = false;
        if (i2 == 0) {
            fctl.b(objC);
            ArrayList arrayList = new ArrayList(fcva.p(ekgbVar, 10));
            Iterator<E> it = ekgbVar.iterator();
            while (it.hasNext()) {
                Optional optionalE = ((ResolvedRecipient) it.next()).g().e();
                optionalE.getClass();
                arrayList.add((aubq) fdct.b(optionalE));
            }
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (((aubq) it2.next()) == null) {
                        break;
                    }
                }
            }
            asxy asxyVar = (asxy) this.a.b();
            List listAe = fcva.ae(arrayList);
            anxeVar.d = (wyg) fdapVar;
            anxeVar.c = 1;
            objC = asxyVar.c(listAe, anxeVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdapVar = anxeVar.d;
            fctl.b(objC);
        }
        Collection collectionValues = ((Map) objC).values();
        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
            z = true;
        } else {
            Iterator it3 = collectionValues.iterator();
            while (it3.hasNext()) {
                if (!((Boolean) fdapVar.invoke(anzd.a(awhq.b(((asts) it3.next()).a())))).booleanValue()) {
                    break;
                }
            }
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
