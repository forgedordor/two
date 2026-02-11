package defpackage;

import android.content.res.Resources;
import android.provider.ContactsContract;
import android.text.TextUtils;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xif extends fcyz implements fdat {
    final /* synthetic */ xij a;
    final /* synthetic */ cyvj b;
    private /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xif(fcxy fcxyVar, xij xijVar, cyvj cyvjVar) {
        super(2, fcxyVar);
        this.a = xijVar;
        this.b = cyvjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((xif) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01ee  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        cywh cywhVar;
        fctl.b(obj);
        StringBuilder sb = new StringBuilder();
        cyvj cyvjVar = this.b;
        sb.append(cyvjVar.i());
        ekqg ekqgVarListIterator = cyvjVar.g().listIterator();
        while (true) {
            xij xijVar = this.a;
            boolean zHasNext = ekqgVarListIterator.hasNext();
            cywhVar = xijVar.i;
            if (!zHasNext) {
                break;
            }
            cyvi cyviVar = (cyvi) ekqgVarListIterator.next();
            if (!TextUtils.isEmpty(cyviVar.b())) {
                CharSequence typeLabel = ContactsContract.CommonDataKinds.Phone.getTypeLabel(cywhVar.a.getResources(), cyviVar.a(), cyviVar.c());
                sb.append("\n[");
                sb.append(typeLabel);
                sb.append("] ");
                sb.append(cyviVar.b());
            }
        }
        ekqg ekqgVarListIterator2 = cyvjVar.b().listIterator();
        while (ekqgVarListIterator2.hasNext()) {
            cyvi cyviVar2 = (cyvi) ekqgVarListIterator2.next();
            if (!TextUtils.isEmpty(cyviVar2.b())) {
                CharSequence typeLabel2 = ContactsContract.CommonDataKinds.Email.getTypeLabel(cywhVar.a.getResources(), cyviVar2.a(), cyviVar2.c());
                sb.append("\n[");
                sb.append(typeLabel2);
                sb.append("] ");
                sb.append(cyviVar2.b());
            }
        }
        ekqg ekqgVarListIterator3 = cyvjVar.a().listIterator();
        while (ekqgVarListIterator3.hasNext()) {
            cyvi cyviVar3 = (cyvi) ekqgVarListIterator3.next();
            if (!TextUtils.isEmpty(cyviVar3.b())) {
                CharSequence typeLabel3 = ContactsContract.CommonDataKinds.StructuredPostal.getTypeLabel(cywhVar.a.getResources(), cyviVar3.a(), cyviVar3.c());
                sb.append("\n[");
                sb.append(typeLabel3);
                sb.append("] ");
                sb.append(cyviVar3.b());
            }
        }
        ekqg ekqgVarListIterator4 = cyvjVar.d().listIterator();
        while (ekqgVarListIterator4.hasNext()) {
            cyvi cyviVar4 = (cyvi) ekqgVarListIterator4.next();
            if (!TextUtils.isEmpty(cyviVar4.b())) {
                CharSequence protocolLabel = ContactsContract.CommonDataKinds.Im.getProtocolLabel(cywhVar.a.getResources(), cyviVar4.a(), cyviVar4.c());
                sb.append("\n[");
                sb.append(protocolLabel);
                sb.append("] ");
                sb.append(cyviVar4.b());
            }
        }
        ekqg ekqgVarListIterator5 = cyvjVar.f().listIterator();
        while (ekqgVarListIterator5.hasNext()) {
            cyvi cyviVar5 = (cyvi) ekqgVarListIterator5.next();
            if (!TextUtils.isEmpty(cyviVar5.b())) {
                CharSequence text = cywhVar.a.getResources().getText(R.string.organization);
                sb.append("\n[");
                sb.append(text);
                sb.append("] ");
                sb.append(cyviVar5.b());
                if (!TextUtils.isEmpty(cyviVar5.c())) {
                    sb.append(" ");
                    sb.append(cyviVar5.c());
                }
            }
        }
        ekqg ekqgVarListIterator6 = cyvjVar.h().listIterator();
        while (ekqgVarListIterator6.hasNext()) {
            cyvi cyviVar6 = (cyvi) ekqgVarListIterator6.next();
            if (!TextUtils.isEmpty(cyviVar6.b())) {
                Resources resources = cywhVar.a.getResources();
                int iA = cyviVar6.a();
                CharSequence charSequenceC = cyviVar6.c();
                if (iA == 0) {
                    if (TextUtils.isEmpty(charSequenceC)) {
                        charSequenceC = resources.getText(R.string.websiteTypeOther);
                        charSequenceC.getClass();
                    }
                    sb.append("\n[");
                    sb.append(charSequenceC);
                    sb.append("] ");
                    sb.append(cyviVar6.b());
                } else {
                    switch (iA) {
                        case 1:
                            charSequenceC = resources.getText(R.string.websiteTypeHomepage);
                            charSequenceC.getClass();
                            break;
                        case 2:
                            charSequenceC = resources.getText(R.string.websiteTypeBlog);
                            charSequenceC.getClass();
                            break;
                        case 3:
                            charSequenceC = resources.getText(R.string.websiteTypeProfile);
                            charSequenceC.getClass();
                            break;
                        case 4:
                            charSequenceC = resources.getText(R.string.websiteTypeHome);
                            charSequenceC.getClass();
                            break;
                        case 5:
                            charSequenceC = resources.getText(R.string.websiteTypeWork);
                            charSequenceC.getClass();
                            break;
                        case 6:
                            charSequenceC = resources.getText(R.string.websiteTypeFtp);
                            charSequenceC.getClass();
                            break;
                    }
                    sb.append("\n[");
                    sb.append(charSequenceC);
                    sb.append("] ");
                    sb.append(cyviVar6.b());
                }
            }
        }
        ekqg ekqgVarListIterator7 = cyvjVar.c().listIterator();
        while (ekqgVarListIterator7.hasNext()) {
            cyvi cyviVar7 = (cyvi) ekqgVarListIterator7.next();
            if (!TextUtils.isEmpty(cyviVar7.b())) {
                CharSequence typeLabel4 = ContactsContract.CommonDataKinds.Event.getTypeLabel(cywhVar.a.getResources(), cyviVar7.a(), cyviVar7.c());
                sb.append("\n[");
                sb.append(typeLabel4);
                sb.append("] ");
                sb.append(cyviVar7.b());
            }
        }
        ekqg ekqgVarListIterator8 = cyvjVar.e().listIterator();
        while (ekqgVarListIterator8.hasNext()) {
            cyvi cyviVar8 = (cyvi) ekqgVarListIterator8.next();
            if (!TextUtils.isEmpty(cyviVar8.b())) {
                sb.append("\n");
                sb.append(cyviVar8.b());
            }
        }
        return sb.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        xif xifVar = new xif(fcxyVar, this.a, this.b);
        xifVar.c = obj;
        return xifVar;
    }
}
