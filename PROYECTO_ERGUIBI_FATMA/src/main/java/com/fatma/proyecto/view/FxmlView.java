package com.fatma.proyecto.view;

import java.util.ResourceBundle;

public enum FxmlView {
	USER {
		@Override
		public String getTitle() {
			return getStringFromResourceBundle("user.title");
		}

		@Override
		public String getFxmlFile() {
			return "/fxml/User.fxml";
		}
	},
	LOGIN {
		@Override
		public String getTitle() {
			return getStringFromResourceBundle("login.title");
		}

		@Override
		public String getFxmlFile() {
			return "/fxml/Login.fxml";
		}
	},
		
		SECRETARIADO {
	        @Override
	        public String getTitle() {
	            return "Secretariado";
	        }

	        @Override
	        public String getFxmlFile() {
	            return "/fxml/Secretariado.fxml";
	        }
	    },
	    ENFERMERIA {
	        @Override
	        public String getTitle() {
	            return "Enfermeria";
	        }

	        @Override
	        public String getFxmlFile() {
	            return "/fxml/Enfermeria.fxml";
	        }
	    },
	    CIRUJANO {
	        @Override
	        public String getTitle() {
	            return "Cirujano";
	        }

	        @Override
	        public String getFxmlFile() {
	            return "/fxml/Cirujano.fxml";
	        }
	    },
	    ADMIN {
	        @Override
	        public String getTitle() {
	            return "Administrador";
	        }

	        @Override
	        public String getFxmlFile() {
	            return "/fxml/Admin.fxml";
	        }
	    
	};
	

	public abstract String getTitle();

	public abstract String getFxmlFile();

	String getStringFromResourceBundle(String key) {
		return ResourceBundle.getBundle("Bundle").getString(key);
	}
}
