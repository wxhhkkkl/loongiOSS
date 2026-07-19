/**
 * 报告版本 render,需提前引入
 */


var _device_report_store = new Ext.data.Store({ 
	fields : ['reportverId', 'reportName'], 
    autoLoad: true,
	proxy: new Ext.data.HttpProxy({method:'post',url : platformPath + 'neReportver/queryList'}),
	reader: new Ext.data.JsonReader({root:'result'},['reportverId','reportName'])
});