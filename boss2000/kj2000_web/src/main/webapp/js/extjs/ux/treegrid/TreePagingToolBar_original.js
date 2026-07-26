/*!
* Ext JS Library 3.2.1
* Copyright(c) 2006-2010 Ext JS, Inc.
* licensing@extjs.com
* http://www.extjs.com/license
*/
/**
 * @class Ext.ux.tree.TreeGridPageBar
 */
    Ext.ux.tree.TreePagingToolbar = Ext.extend(Ext.Toolbar, {
    	recordCount:0,
        pageSize: 20,
        displayMsg: "第{0}条到{1}条,共{2}条",
        emptyMsg: "无数据",
        beforePageText: "第",
        afterPageText: "页,总 {0}页",
        firstText: "首页",
        prevText: "上一页",
        nextText: "下一页",
        lastText: "末页",
        refreshText: "刷新",
        initComponent: function() {
            var c = [this.first = new Ext.Toolbar.Button({
                tooltip: this.firstText,
                overflowText: this.firstText,
                iconCls: "x-tbar-page-first",
                disabled: true,
                handler: this.moveFirst,
                scope: this
            }), this.prev = new Ext.Toolbar.Button({
                tooltip: this.prevText,
                overflowText: this.prevText,
                iconCls: "x-tbar-page-prev",
                disabled: true,
                handler: this.movePrevious,
                scope: this
            }), "-", this.beforePageText, this.inputItem = new Ext.form.NumberField({
                cls: "x-tbar-page-number",
                allowDecimals: false,
                allowNegative: false,
                enableKeyEvents: true,
                selectOnFocus: true,
                submitValue: false,
                listeners: {
                    scope: this,
                    keydown: this.onPagingKeyDown,
                    blur: this.onPagingBlur
                }
            }), this.afterTextItem = new Ext.Toolbar.TextItem({
                text: String.format(this.afterPageText, 1)
            }), "-", this.next = new Ext.Toolbar.Button({
                tooltip: this.nextText,
                overflowText: this.nextText,
                iconCls: "x-tbar-page-next",
                disabled: true,
                handler: this.moveNext,
                scope: this
            }), this.last = new Ext.Toolbar.Button({
                tooltip: this.lastText,
                overflowText: this.lastText,
                iconCls: "x-tbar-page-last",
                disabled: true,
                handler: this.moveLast,
                scope: this
            }), "-", this.refresh = new Ext.Toolbar.Button({
                tooltip: this.refreshText,
                overflowText: this.refreshText,
                iconCls: "x-tbar-loading",
                handler: this.doRefresh,
                scope: this
            })];
    
            var b = this.items || this.buttons || [];
            if (this.prependButtons) {
                this.items = b.concat(c);
            } else {
                this.items = c.concat(b);
            }
            delete this.buttons;
            if (this.displayInfo) {
                //this.items.push("->");
                this.items.push(this.displayItem = new Ext.Toolbar.TextItem({}));
            }
            this.pageIndex=0;
            Ext.ux.tree.TreePagingToolbar.superclass.initComponent.call(this);
            this.addEvents("change", "beforechange", "loaddata");
            this.initPageInfo();
            this.updateInfo();
        },
        reset: function(recordCount,pageSize){
        	this.pageSize = pageSize;
        	this.recordCount = recordCount;
            this.initPageInfo();
            this.updateInfo();
            this.doLoad(0);
        },
        initPageInfo: function() {
        	this.pageCount = Math.ceil(this.recordCount / this.pageSize);
			this.pageIndex = (this.pageIndex == 0 && this.pageCount > 0) ? 1 : this.pageIndex;
			this.pageIndex = this.pageIndex > this.pageCount ? this.pageCount : this.pageIndex;
			this.setPageIndex(this.pageIndex);
        },
        updateInfo: function() {
    		this.first.setDisabled(this.pageIndex <= 1);
            this.prev.setDisabled(this.pageIndex <= 1);
            this.next.setDisabled(this.pageIndex == this.pageCount);
            this.last.setDisabled(this.pageIndex == this.pageCount);
            
            var that = this;
            setTimeout(function(){that.refresh.enable();},250);
            
            if (this.inputItem && this.afterTextItem) {
            	this.inputItem.setValue(this.pageIndex);
            	this.afterTextItem.setText(String.format(this.afterPageText, this.pageCount));
            }
            
            if (this.displayItem) {
	            this.displayItem.setText(this.recordCount==0 ? this.emptyMsg : String.format(this.displayMsg,this.pageStart+1,this.pageEnd,this.recordCount));
            }
        },
        getPageData: function() {
            return {
                total: this.recordCount,
                start: this.pageStart,
                activePage: this.pageIndex,
                pages: this.pageCount
            };
        },
        readPage: function(e) {
            var b = this.inputItem.getValue(),c;
            if (!b || isNaN(c = parseInt(b, 10))) {
                this.inputItem.setValue(e.activePage);
                return false;
            }
            return c;
        },
        onPagingFocus: function() {
            this.inputItem.select();
        },
        onPagingBlur: function(b) {
            this.inputItem.setValue(this.getPageData().activePage);
        },
        onPagingKeyDown: function(i, h) {
            var c = h.getKey(),
                j = this.getPageData(),
                g;
            if (c == h.RETURN) {
                h.stopEvent();
                g = this.readPage(j);
                if (g !== false) {
                    g = Math.min(Math.max(1, g), j.pages);
                    this.setPageIndex(g);
                    this.doLoad(0);
                }
            } else {
                if (c == h.HOME || c == h.END) {
                    h.stopEvent();
                    g = c == h.HOME ? 1 : j.pages;
                    i.setValue(g);
                } else {
                    if (c == h.UP || c == h.PAGEUP || c == h.DOWN || c == h.PAGEDOWN) {
                        h.stopEvent();
                        if ((g = this.readPage(j))) {
                            var b = h.shiftKey ? 10 : 1;
                            if (c == h.DOWN || c == h.PAGEDOWN) {
                                b *= -1;
                            }
                            g += b;
                            if (g >= 1 & g <= j.pages) {
                                i.setValue(g);
                            }
                        }
                    }
                }
            }
        },
        setPageIndex: function(pageIndex) {
			this.pageIndex = pageIndex;
			this.pageStart = ((this.pageCount == 0 ? 1 : this.pageIndex) - 1) * this.pageSize;
            this.pageEnd =  this.pageIndex * this.pageSize>this.recordCount ? this.recordCount:this.pageIndex * this.pageSize;
        },
        getParams: function() {
			return this.paramNames;
        },
        beforeLoad: function() {
            if (this.rendered && this.refresh) {
                this.refresh.disable();
            }
        },
        onLoad: function() {
            if (!this.rendered) {
                return;
            }
			/*
	            var g = this.getParams();
	            this.cursor = (j.params && j.params[g.start]) ? j.params[g.start] : 0;
			*/
            
            this.fireEvent("loaddata", this, this.getPageData());
            this.fireEvent("change", this, this.getPageData());
            this.updateInfo();
        },
        doLoad: function(actionType) {
        	if ( ! this.fireEvent("beforechange", this, this.getPageData())) {
                return;
            }
            this.beforeLoad();
		    if (actionType == 1) {
				if (this.pageIndex > 1) {
					this.setPageIndex(1);
				}
			} else if (actionType == 2) {
				if (this.pageIndex > 1) {
					this.setPageIndex(this.pageIndex - 1);
				}
			} else if (actionType == 3) {
				if (this.pageIndex < this.pageCount) {
					this.setPageIndex(this.pageIndex + 1);
				}
			} else if (actionType == 4) {
				if (this.pageIndex < this.pageCount) {
					this.setPageIndex(this.pageCount);
				}
			}
            this.onLoad();
        },
        moveFirst: function() {
            this.doLoad(1);
        },
        movePrevious: function() {
            this.doLoad(2);
        },
        moveNext: function() {
            this.doLoad(3);
        },
        moveLast: function() {
            this.doLoad(4);
        },
        doRefresh: function() {
            this.doLoad(0);
        },
        onDestroy: function() {
            Ext.ux.tree.TreePagingToolbar.superclass.onDestroy.call(this);
        }
    });

Ext.reg("treePagingToolbar", Ext.ux.tree.TreePagingToolbar);
