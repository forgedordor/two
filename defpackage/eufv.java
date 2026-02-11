/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.content.Intent
 *  android.net.Uri
 *  android.os.Bundle
 *  android.text.TextUtils
 */
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.knowledge.cerebra.sense.textclassifier.lib3.NamedVariant;
import com.google.knowledge.cerebra.sense.textclassifier.lib3.RemoteActionTemplate;

public final class eufv {
    public static Bundle a(NamedVariant[] namedVariantArray) {
        if (namedVariantArray == null) {
            return Bundle.EMPTY;
        }
        Bundle bundle = new Bundle();
        block11: for (int i = 0; i < namedVariantArray.length; ++i) {
            NamedVariant namedVariant = namedVariantArray[i];
            if (namedVariant == null) continue;
            switch (namedVariant.b) {
                default: {
                    bundle.putBundle(namedVariant.a, eufv.a(namedVariant.l));
                    continue block11;
                }
                case 9: {
                    bundle.putIntArray(namedVariant.a, namedVariant.k);
                    continue block11;
                }
                case 8: {
                    bundle.putFloatArray(namedVariant.a, namedVariant.j);
                    continue block11;
                }
                case 7: {
                    bundle.putStringArray(namedVariant.a, namedVariant.i);
                    continue block11;
                }
                case 6: {
                    bundle.putString(namedVariant.a, namedVariant.h);
                    continue block11;
                }
                case 5: {
                    bundle.putBoolean(namedVariant.a, namedVariant.g);
                    continue block11;
                }
                case 4: {
                    bundle.putDouble(namedVariant.a, namedVariant.f);
                    continue block11;
                }
                case 3: {
                    bundle.putFloat(namedVariant.a, namedVariant.e);
                    continue block11;
                }
                case 2: {
                    bundle.putLong(namedVariant.a, namedVariant.d);
                    continue block11;
                }
                case 1: {
                    bundle.putInt(namedVariant.a, namedVariant.c);
                }
            }
        }
        return bundle;
    }

    public static final ekgb b(RemoteActionTemplate[] remoteActionTemplateArray) {
        int n = remoteActionTemplateArray.length;
        if (n == 0) {
            int n2 = ekgb.d;
            return ekoe.a;
        }
        int n3 = ekgb.d;
        ekfw ekfw2 = new ekfw();
        for (n3 = 0; n3 < n; ++n3) {
            Object object;
            String string;
            String string2;
            String string3;
            RemoteActionTemplate remoteActionTemplate;
            block15: {
                block11: {
                    block14: {
                        block13: {
                            block12: {
                                block10: {
                                    remoteActionTemplate = remoteActionTemplateArray[n3];
                                    if (remoteActionTemplate != null) break block10;
                                    eufs.a("Invalid RemoteActionTemplate: is null");
                                    break block11;
                                }
                                string3 = remoteActionTemplate.b;
                                if (!TextUtils.isEmpty((CharSequence)string3) || !TextUtils.isEmpty((CharSequence)remoteActionTemplate.a)) break block12;
                                eufs.a("Invalid RemoteActionTemplate: title is null");
                                break block11;
                            }
                            string2 = remoteActionTemplate.c;
                            if (!TextUtils.isEmpty((CharSequence)string2)) break block13;
                            eufs.a("Invalid RemoteActionTemplate: description is null");
                            break block11;
                        }
                        string = remoteActionTemplate.j;
                        if (TextUtils.isEmpty((CharSequence)string)) break block14;
                        eufs.a("Invalid RemoteActionTemplate: package name is set");
                        break block11;
                    }
                    object = remoteActionTemplate.e;
                    if (!TextUtils.isEmpty((CharSequence)object)) break block15;
                    eufs.a("Invalid RemoteActionTemplate: intent action not set");
                }
                eufs.a("Invalid RemoteActionTemplate skipped.");
                continue;
            }
            String string4 = remoteActionTemplate.a;
            String string5 = remoteActionTemplate.d;
            Intent intent = new Intent((String)object);
            object = remoteActionTemplate.f;
            boolean bl = TextUtils.isEmpty((CharSequence)object);
            String string6 = null;
            object = bl ? null : Uri.parse((String)object).normalizeScheme();
            String string7 = remoteActionTemplate.g;
            if (!TextUtils.isEmpty((CharSequence)string7)) {
                string6 = Intent.normalizeMimeType((String)string7);
            }
            intent.setDataAndType((Uri)object, string6);
            object = remoteActionTemplate.h;
            int n4 = object == null ? 0 : (Integer)object;
            intent.setFlags(n4);
            if (!TextUtils.isEmpty((CharSequence)string)) {
                intent.setPackage(string);
            }
            if ((object = remoteActionTemplate.i) != null) {
                for (n4 = 0; n4 < ((String[])object).length; ++n4) {
                    string6 = object[n4];
                    if (string6 == null) continue;
                    intent.addCategory(string6);
                }
            }
            intent.putExtras(eufv.a(remoteActionTemplate.k));
            if (!intent.hasExtra("android.view.textclassifier.extra.FROM_TEXT_CLASSIFIER")) {
                intent.putExtra("android.view.textclassifier.extra.FROM_TEXT_CLASSIFIER", Bundle.EMPTY);
            }
            n4 = (object = remoteActionTemplate.l) == null ? 0 : (Integer)object;
            object = new eufu(string4, string3, string2, string5, intent, n4);
            ekfw2.h(object);
        }
        return ekfw2.g();
    }
}
