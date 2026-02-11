package defpackage;

import android.content.ContentUris;
import android.net.Uri;
import android.provider.ContactsContract;
import com.google.android.gms.appdatasearch.SearchResults;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import com.google.common.util.concurrent.ListenableFuture;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ajpr extends fcyz implements fdat {
    int a;
    final /* synthetic */ defn b;
    final /* synthetic */ ajps c;
    final /* synthetic */ dzub d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ajpr(defn defnVar, ajps ajpsVar, dzub dzubVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = defnVar;
        this.c = ajpsVar;
        this.d = dzubVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ajpr) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:55:0x015d  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objC;
        Iterator<dbje> it;
        String strB;
        eyea eyeaVar;
        String strA;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            objC = obj;
        } else {
            ListenableFuture listenableFutureA = drgi.a(this.b);
            this.a = 1;
            objC = fdxs.c(listenableFutureA, this);
            if (objC == fcylVar) {
                return fcylVar;
            }
        }
        ajps ajpsVar = this.c;
        SearchResults searchResults = (SearchResults) objC;
        ((dzuc) ajpsVar.d.b()).f(this.d, cqjd.a, null, dzua.SUCCESS);
        searchResults.getClass();
        int i2 = ekgb.d;
        ekfw ekfwVar = new ekfw();
        Iterator<dbje> it2 = searchResults.iterator();
        while (it2.hasNext()) {
            dbje next = it2.next();
            try {
                strB = next.b();
            } catch (NumberFormatException e) {
                it = it2;
                eksl ekslVar = (eksl) ((eksl) ajps.a.j()).g(e);
                ekslVar.X(new ekrz(String.valueOf(next.b()), String.class, false, false), "result.uri");
                ekslVar.q("Could not parse contact ID");
            }
            if (strB != null) {
                String string = ContactsContract.Contacts.CONTENT_URI.toString();
                string.getClass();
                long id = fdgn.t(strB, string) ? ContentUris.parseId(Uri.parse(strB)) : Long.parseLong(strB);
                ByteBuffer byteBufferC = next.c();
                if (byteBufferC != null && byteBufferC.hasRemaining()) {
                    try {
                        eyeaVar = (eyea) evsn.parseFrom(eyea.a, byteBufferC, evrr.a());
                        eyeaVar.getClass();
                        strA = ajps.a(eyeaVar, "name");
                    } catch (evtj e2) {
                        it = it2;
                        ((eksl) ((eksl) ajps.a.j()).g(e2)).q("Could not parse section thing proto.");
                    }
                    if (strA.length() != 0) {
                        String strA2 = ajps.a(eyeaVar, "image");
                        String strA3 = ajps.a(eyeaVar, "identifier");
                        String strA4 = ajps.a(eyeaVar, ConversationSuggestion.SUGGESTION_PROPERTY_MAP_LABEL);
                        evtg evtgVar = eyeaVar.b;
                        evtgVar.getClass();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : evtgVar) {
                            if (((eydy) obj2).b().equals("contactPoint")) {
                                arrayList.add(obj2);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList(fcva.p(arrayList, 10));
                        Iterator it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            arrayList2.add(((eydy) it3.next()).c());
                        }
                        List list = (List) fcva.P(arrayList2);
                        if (list == null) {
                            list = fcvo.a;
                        }
                        ekfe ekfeVar = new ekfe();
                        Iterator it4 = list.iterator();
                        while (it4.hasNext()) {
                            eyea eyeaVar2 = (eyea) it4.next();
                            String strA5 = ajps.a(eyeaVar2, ConversationSuggestion.SUGGESTION_PROPERTY_MAP_LABEL);
                            for (eydx eydxVar : eyeaVar2.b) {
                                Iterator it5 = it4;
                                String str = eydxVar.b;
                                Iterator<dbje> it6 = it2;
                                int iHashCode = str.hashCode();
                                String str2 = strA2;
                                if (iHashCode != 96619420) {
                                    if (iHashCode == 783201284 && str.equals("telephone")) {
                                        evtg evtgVar2 = eydxVar.c;
                                        evtgVar2.getClass();
                                        ArrayList arrayList3 = new ArrayList();
                                        for (Object obj3 : evtgVar2) {
                                            if (!bbcf.c((String) obj3)) {
                                                arrayList3.add(obj3);
                                            }
                                        }
                                        if (!arrayList3.isEmpty()) {
                                            ekfeVar.c(strA5).addAll(arrayList3);
                                        }
                                    }
                                } else if (str.equals("email")) {
                                }
                                it4 = it5;
                                it2 = it6;
                                strA2 = str2;
                            }
                        }
                        it = it2;
                        String str3 = strA2;
                        ekfw ekfwVar2 = new ekfw();
                        Iterator it7 = ekfeVar.x().iterator();
                        while (it7.hasNext()) {
                            Iterator it8 = ekfeVar.c((String) it7.next()).iterator();
                            while (it8.hasNext()) {
                                ekfwVar2.h(ajpsVar.e.n((String) it8.next()));
                            }
                        }
                        ekgb ekgbVarG = ekfwVar2.g();
                        ekgbVarG.getClass();
                        ekqh it9 = ekgbVarG.iterator();
                        int i3 = 0;
                        while (it9.hasNext()) {
                            E next2 = it9.next();
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                fcva.m();
                            }
                            alqm alqmVar = (alqm) next2;
                            String str4 = id + "_" + i3;
                            alqmVar.getClass();
                            ekfwVar.h(new ajpt(str4, strA3, strA, alqmVar, strA4, alqmVar.F().toString(), str3.length() == 0 ? null : Uri.parse(str3)));
                            i3 = i4;
                        }
                        it2 = it;
                    }
                }
            }
        }
        ekgb ekgbVarG2 = ekfwVar.g();
        ekgbVarG2.getClass();
        ((dzuc) this.c.d.b()).f(this.d, cqjd.f, null, dzua.SUCCESS);
        return ekgbVarG2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ajpr(this.b, this.c, this.d, fcxyVar);
    }
}
