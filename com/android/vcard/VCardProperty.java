package com.android.vcard;

import android.util.Log;
import defpackage.qyl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public class VCardProperty {
    private static final String LOG_TAG = "vCard";
    private byte[] byteValue;
    private qyl dataUri;
    private List<String> groupList;
    private String name;
    private final Map<String, Collection<String>> parameterMap = new HashMap();
    private String rawValue;
    private List<String> valueList;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void addGroup(String str) {
        if (this.groupList == null) {
            this.groupList = new ArrayList();
        }
        this.groupList.add(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void addParameter(String str, String str2) {
        Collection<String> hashSet;
        if (this.parameterMap.containsKey(str)) {
            hashSet = this.parameterMap.get(str);
        } else {
            hashSet = str.equals(VCardConstants.PARAM_TYPE) ? new HashSet<>() : new ArrayList<>();
            this.parameterMap.put(str, hashSet);
        }
        hashSet.add(str2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void addValues(List<String> list) {
        List<String> list2 = this.valueList;
        if (list2 == null) {
            this.valueList = new ArrayList(list);
        } else {
            list2.addAll(list);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public byte[] getByteValue() {
        return this.byteValue;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qyl getDataUri() {
        return this.dataUri;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public List<String> getGroupList() {
        return this.groupList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String getName() {
        return this.name;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Map<String, Collection<String>> getParameterMap() {
        return this.parameterMap;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Collection<String> getParameters(String str) {
        return this.parameterMap.get(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String getRawValue() {
        return this.rawValue;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public List<String> getValueList() {
        return this.valueList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setByteValue(byte[] bArr) {
        this.byteValue = bArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setDataUri(qyl qylVar) {
        this.dataUri = qylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setName(String str) {
        String str2 = this.name;
        if (str2 != null) {
            Log.w("vCard", String.format("Property name is re-defined (existing: %s, requested: %s", str2, str));
        }
        this.name = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setParameter(String str, String str2) {
        this.parameterMap.clear();
        addParameter(str, str2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setRawValue(String str) {
        this.rawValue = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setValues(List<String> list) {
        this.valueList = list;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setValues(String... strArr) {
        this.valueList = Arrays.asList(strArr);
    }

    public void addValues(String... strArr) {
        List<String> list = this.valueList;
        if (list == null) {
            this.valueList = Arrays.asList(strArr);
        } else {
            Collections.addAll(list, strArr);
        }
    }
}
