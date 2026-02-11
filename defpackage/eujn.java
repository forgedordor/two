package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.UserManager;
import android.text.SpannableString;
import android.text.style.URLSpan;
import android.text.util.Linkify;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import android.view.textclassifier.TextLinks;
import j$.time.TimeConversions;
import j$.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eujn extends eukg {
    public static final /* synthetic */ int b = 0;
    public final TextClassifier a;
    private final Context c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eujn(Context context, TextClassifier textClassifier) {
        this.c = context;
        textClassifier.getClass();
        this.a = textClassifier;
        if (eujh.b == null) {
            int i = eujg.a;
            Context applicationContext = context.getApplicationContext();
            PackageManager packageManager = applicationContext.getPackageManager();
            Object systemService = applicationContext.getSystemService("user");
            Bundle userRestrictions = systemService instanceof UserManager ? ((UserManager) systemService).getUserRestrictions() : new Bundle();
            applicationContext.getClass();
            packageManager.getClass();
            userRestrictions.getClass();
            eujh.b = new eujh();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eukg
    public final eukb a(euka eukaVar) {
        c();
        return Build.VERSION.SDK_INT >= 28 ? eukb.b(this.c, this.a.classifyText(new TextClassification.Request.Builder(eukaVar.a, eukaVar.b, eukaVar.c).setDefaultLocales(euii.a(eukaVar.d)).setReferenceTime(TimeConversions.convert((ZonedDateTime) null)).build())) : eukb.b(this.c, this.a.classifyText(eukaVar.a, eukaVar.b, eukaVar.c, euii.a(eukaVar.d)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:106:0x00a6 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:107:0x00a6 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01c6  */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.os.Bundle, android.text.util.Linkify$MatchFilter] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v4 */
    @Override // defpackage.eukg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eult b(eulp eulpVar) {
        int i;
        int i2;
        int i3;
        int i4;
        c();
        ?? r2 = 0;
        int i5 = 0;
        int i6 = 28;
        if (Build.VERSION.SDK_INT >= 28) {
            TextClassifier textClassifier = this.a;
            CharSequence charSequence = eulpVar.a;
            TextLinks textLinksGenerateLinks = textClassifier.generateLinks(new TextLinks.Request.Builder(charSequence).setDefaultLocales(null).setEntityConfig(eulpVar.b.a()).build());
            int i7 = eult.f;
            textLinksGenerateLinks.getClass();
            charSequence.getClass();
            Collection links = textLinksGenerateLinks.getLinks();
            String string = charSequence.toString();
            string.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator it = links.iterator();
            while (it.hasNext()) {
                TextLinks.TextLink textLinkM25m = abn$$ExternalSyntheticApiModelOutline0.m25m(it.next());
                int start = textLinkM25m.getStart();
                int end = textLinkM25m.getEnd();
                textLinkM25m.getClass();
                int entityCount = textLinkM25m.getEntityCount();
                csq csqVar = new csq(entityCount);
                for (int i8 = 0; i8 < entityCount; i8++) {
                    String entity = textLinkM25m.getEntity(i8);
                    csqVar.put(entity, Float.valueOf(textLinkM25m.getConfidenceScore(entity)));
                }
                eulk.b(start, end, csqVar, arrayList);
            }
            return eulk.a(string, arrayList, null);
        }
        Collection<String> collectionB = eulpVar.b.b(eujh.a);
        String string2 = eulpVar.a.toString();
        string2.getClass();
        ArrayList arrayList2 = new ArrayList();
        for (String str : collectionB) {
            int iHashCode = str.hashCode();
            int i9 = 2;
            if (iHashCode != 116079) {
                if (iHashCode != 96619420) {
                    i = (iHashCode == 106642798 && str.equals("phone")) ? 1 : -1;
                } else if (str.equals("email")) {
                    i = 2;
                }
            } else if (str.equals("url")) {
                i = i5;
            }
            if (i == 0) {
                i9 = 1;
            } else if (i == 1) {
                i9 = 4;
            } else if (i != 2) {
                i9 = i5;
            }
            if (i9 != 0) {
                SpannableString spannableString = new SpannableString(string2);
                if (Build.VERSION.SDK_INT < i6) {
                    URLSpan[] uRLSpanArr = (URLSpan[]) spannableString.getSpans(i5, spannableString.length(), URLSpan.class);
                    for (int length = uRLSpanArr.length - 1; length >= 0; length--) {
                        spannableString.removeSpan(uRLSpanArr[length]);
                    }
                    if ((i9 & 4) != 0) {
                        Linkify.addLinks(spannableString, 4);
                    }
                    ArrayList arrayList3 = new ArrayList();
                    if ((i9 & 1) != 0) {
                        lbx.a(arrayList3, spannableString, lcc.c, new String[]{"http://", "https://", "rtsp://"}, Linkify.sUrlMatchFilter);
                    }
                    if ((i9 & 2) != 0) {
                        lbx.a(arrayList3, spannableString, lcc.d, new String[]{"mailto:"}, r2);
                    }
                    URLSpan[] uRLSpanArr2 = (URLSpan[]) spannableString.getSpans(i5, spannableString.length(), URLSpan.class);
                    int length2 = uRLSpanArr2.length;
                    for (int i10 = i5; i10 < length2; i10++) {
                        URLSpan uRLSpan = uRLSpanArr2[i10];
                        lbw lbwVar = new lbw();
                        lbwVar.a = uRLSpan;
                        lbwVar.c = spannableString.getSpanStart(uRLSpan);
                        lbwVar.d = spannableString.getSpanEnd(uRLSpan);
                        arrayList3.add(lbwVar);
                    }
                    Collections.sort(arrayList3, lbx.a);
                    int size = arrayList3.size();
                    int i11 = i5;
                    while (true) {
                        int i12 = size - 1;
                        if (i11 >= i12) {
                            break;
                        }
                        lbw lbwVar2 = (lbw) arrayList3.get(i11);
                        int i13 = i11 + 1;
                        lbw lbwVar3 = (lbw) arrayList3.get(i13);
                        int i14 = lbwVar2.c;
                        int i15 = lbwVar3.c;
                        if (i14 > i15 || (i2 = lbwVar2.d) <= i15) {
                            i11 = i13;
                        } else {
                            int i16 = lbwVar3.d;
                            int i17 = (i16 > i2 && (i3 = i2 - i14) <= (i4 = i16 - i15)) ? i3 < i4 ? i11 : -1 : i13;
                            if (i17 != -1) {
                                URLSpan uRLSpan2 = ((lbw) arrayList3.get(i17)).a;
                                if (uRLSpan2 != null) {
                                    spannableString.removeSpan(uRLSpan2);
                                }
                                arrayList3.remove(i17);
                                size = i12;
                            }
                        }
                    }
                    if (arrayList3.size() != 0) {
                        int size2 = arrayList3.size();
                        for (int i18 = 0; i18 < size2; i18++) {
                            lbw lbwVar4 = (lbw) arrayList3.get(i18);
                            if (lbwVar4.a == null) {
                                spannableString.setSpan(new URLSpan(lbwVar4.b), lbwVar4.c, lbwVar4.d, 33);
                            }
                        }
                    } else {
                        r2 = 0;
                        i5 = 0;
                        i6 = 28;
                    }
                } else if (Linkify.addLinks(spannableString, i9)) {
                }
                for (URLSpan uRLSpan3 : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
                    eulk.b(spannableString.getSpanStart(uRLSpan3), spannableString.getSpanEnd(uRLSpan3), Collections.singletonMap(str, Float.valueOf(1.0f)), arrayList2);
                }
                i5 = 0;
                r2 = 0;
                i6 = 28;
            }
        }
        return eulk.a(string2, arrayList2, r2);
    }
}
