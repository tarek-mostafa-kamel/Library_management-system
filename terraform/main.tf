    provider "aws" {
    region = var.aws_region
    }

    # Get Latest Ubuntu 24.04 LTS AMI
    data "aws_ami" "ubuntu" {
    most_recent = true
    owners      = ["099720109477"]

    filter {
        name   = "name"
        values = ["ubuntu/images/hvm-ssd-gp3/ubuntu-noble-24.04-amd64-server-*"]
    }

    filter {
        name   = "architecture"
        values = ["x86_64"]
    }
    }

    # Security Group
    resource "aws_security_group" "library_sg" {
    name        = "library-security-group"
    description = "Allow SSH access"

    ingress {
        description = "SSH"
        from_port   = 22
        to_port     = 22
        protocol    = "tcp"
        cidr_blocks = [var.my_ip]
    }

    egress {
        from_port   = 0
        to_port     = 0
        protocol    = "-1"
        cidr_blocks = ["0.0.0.0/0"]
    }
    }

    # EC2 Instance
    resource "aws_instance" "library_server" {
    ami           = data.aws_ami.ubuntu.id
    instance_type = "t3.micro"

    key_name               = var.key_name
    vpc_security_group_ids = [aws_security_group.library_sg.id]

    user_data = <<-EOF
        #!/bin/bash
        apt-get update -y
        apt-get install -y docker.io git
        systemctl enable docker
        systemctl start docker
        usermod -aG docker ubuntu
    EOF
    }
